(defproject hello-world-api "0.1.0-SNAPSHOT"
  :description "FIXME: write description"
  :url "http://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.10.0"]
                 ; Web / Routing
                 [ring/ring-core "1.9.6"]
                 [ring/ring-jetty-adapter "1.9.6"]
                 [ring/ring-json "0.5.1"]
                 [ring/ring-defaults "0.7.0"]
                 [compojure "1.7.0"]
                 ; HTML Templates
                 [selmer "1.13.1"]
                 ; Database
                 [org.postgresql/postgresql "42.7.1"]
                 [org.clojure/java.jdbc "0.7.12"]
                 [com.zaxxer/HikariCP "5.1.0"]]
  :main ^:skip-aot hello-world-api.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all}
             :dev {:dependencies [[javax.servlet/servlet-api "2.5"]]}})
