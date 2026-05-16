(ns hello-world-api.handler
  (:require [compojure.core :refer [defroutes GET]]
            [compojure.route :as route]
            [ring.middleware.json :refer [wrap-json-response]]
            [ring.middleware.params :refer [wrap-params]]
            [hello-world-api.helloworldservice :as hws]
            [selmer.parser :refer [render-file]]
            [ring.util.response :refer [response]]))

; Middleware
(defn logging-middleware [handler]
  (fn [request]
    (let [method (:request-method request)
          uri (:uri request)
          query-string (:query-string request)]
      (println (str method " " uri " " query-string)))

    ; End with this to keep the request moving along
    (handler request)))

(defn wrap-error-handler [handler]
  (fn [request]
    (try
      (handler request)
      (catch Exception e
        {:status 500
         :headers {"Content-Type" "text/html"}
         :body (str "<h1>Something went wrong</h1> <p>" (.getMessage e))}))))
; /Middleware

; Routes
(defroutes app-routes
  ; document routes
  (GET "/" [] (render-file "public/templates/home.html"
                           {:title "Home"
                            :message "Welcome!!!"}))

  ; api endpoints
  (GET "/api/" [] (response (hws/get-hello-world-response)))
  (GET "/api/error" [] (response (hws/get-hello-world-exception)))
  (GET "/api/greet" [name age]
    (response {:name (str name) :age (Integer/parseInt age)}))
  (route/not-found "<h1>404 Not Found</h1>"))
; /Routes

(def app
  (-> app-routes
      logging-middleware
      wrap-params
      wrap-error-handler
      wrap-json-response))
