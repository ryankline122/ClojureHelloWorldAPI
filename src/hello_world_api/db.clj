(ns hello-world-api.db
  (:require [clojure.java.jdbc :as jdbc])
  (:import (com.zaxxer.hikari HikariConfig HikariDataSource)))

(defonce db-pool (atom nil))

(defn create-pool [db-config]
  (let [config (HikariConfig.)]
    (.setJdbcUrl config (str "jdbc:postgresql://"
                             (:host db-config)
                             ":"
                             (:port db-config)
                             "/"
                             (:database db-config)))
    (.setUsername config (:user db-config))
    (.setPassword config (:password db-config))
    (.setMaximumPoolSize config (:pool-size db-config 10))
    (HikariDataSource. config)))

(defn init-db [db-config]
  (reset! db-pool (create-pool db-config))
  (println "Database pool initialized"))

(defn close-db []
  (when @db-pool
    (.close @db-pool)
    (reset! db-pool nil)
    (println "Database pool closed")))

(defn get-pool []
  {:datasource @db-pool})

(defn query [sql-vec]
  (jdbc/query (get-pool) sql-vec))

; '!' indicates a side-effect. In this case writing data to the db
(defn execute! [sql-vec]
  (jdbc/execute! (get-pool) sql-vec))

(defn insert! [table record]
  (jdbc/insert! (get-pool) table record))

(defn update! [table set-map where-clause]
  (jdbc/update! (get-pool) table set-map where-clause))
