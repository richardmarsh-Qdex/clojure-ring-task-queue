(defproject task-queue "0.1.0-SNAPSHOT"
  :description "Task Queue System built with Clojure and Ring"
  :dependencies [[org.clojure/clojure "1.11.1"]
                 [ring/ring-core "1.9.5"]
                 [ring/ring-jetty-adapter "1.9.5"]
                 [ring/ring-json "0.5.1"]
                 [compojure "1.7.0"]
                 [cheshire "5.11.0"]
                 [org.clojure/java.jdbc "0.7.12"]
                 [org.postgresql/postgresql "42.5.4"]
                 [migratus "1.3.8"]
                 [environ "1.2.0"]]
  :main task-queue.core
  :plugins [[lein-ring "0.12.6"]]
  :ring {:handler task-queue.core/app})
