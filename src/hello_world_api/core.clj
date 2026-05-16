(ns hello-world-api.core
  (:require [ring.adapter.jetty :refer [run-jetty]]
            [hello-world-api.db :as db]
            [hello-world-api.handler :refer [app]])
  (:gen-class))

(defn -main []
  (let [db-config {:host "localhost"
                   :port 5432
                   :database "postgres"
                   :user "postgres"
                   :password "postgres_password"
                   :pool-size 10}]
    ; Initialize database
    (db/init-db db-config)

    ; Create tables on startup
    (try
      (db/execute! ["CREATE TABLE IF NOT EXISTS greetings (
                      id SERIAL PRIMARY KEY,
                      name VARCHAR(255) NOT NULL,
                      message VARCHAR(500) NOT NULL,
                      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"])
      (println "Database tables initialized")
      (catch Exception e
        (println "Error initializing tables: " (.getMessage e))))

    (println "Starting server on http://localhost:3000")
    (run-jetty app {:port 3000 :join? false})))

