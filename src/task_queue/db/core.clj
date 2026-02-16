(ns task-queue.db.core
  (:require [clojure.java.jdbc :as jdbc]
            [environ.core :refer [env]]))

(def db-spec
  {:dbtype "postgresql"
   :dbname (env :db-name "task_queue")
   :user (env :db-user "postgres")
   :password (env :db-password "postgres")
   :host (env :db-host "localhost")
   :port (Integer/parseInt (or (env :db-port) "5432"))})

(defn get-all-tasks []
  (jdbc/query db-spec
    ["SELECT * FROM tasks ORDER BY created_at DESC"]))

(defn get-task-by-id [id]
  (first (jdbc/query db-spec
    ["SELECT * FROM tasks WHERE id = ?" id])))

(defn create-task [task-data]
  (jdbc/insert! db-spec :tasks
    {:title (:title task-data)
     :description (:description task-data)
     :priority (:priority task-data "normal")
     :status "pending"
     :created_at (java.time.Instant/now)}))

(defn update-task [id task-data]
  (let [result (jdbc/update! db-spec :tasks
                task-data
                ["id = ?" id])]
    (> (first result) 0)))

(defn delete-task [id]
  (let [result (jdbc/delete! db-spec :tasks
                ["id = ?" id])]
    (> (first result) 0)))

(defn get-all-workers []
  (jdbc/query db-spec
    ["SELECT * FROM workers ORDER BY created_at DESC"]))

(defn create-worker [worker-data]
  (jdbc/insert! db-spec :workers
    {:name (:name worker-data)
     :status "active"
     :created_at (java.time.Instant/now)}))
