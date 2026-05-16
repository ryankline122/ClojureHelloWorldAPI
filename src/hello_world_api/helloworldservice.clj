(ns hello-world-api.helloworldservice
  (:require [hello-world-api.db :as db]))

(defn get-first-message []
  ; SQL query as a vector: [sql-string param1 param2 ...]
  ; '?' uses parameterization
  (str (:m (first (db/query ["SELECT message AS m FROM greetings WHERE id = ?" 1])))))

(defn get-hello-world-response []
  ; The :greetings is the table name
  ; The map contains column-value pairs
  ; Returns: [1] (the inserted row count)
  (db/insert! :greetings {:name "Unknown" :message "GET /api"})
  {:message (get-first-message)})

(defn get-hello-world-exception []
  (throw (Exception. "Test error")))

