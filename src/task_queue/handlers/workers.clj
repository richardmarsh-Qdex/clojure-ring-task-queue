(ns task-queue.handlers.workers
  (:require [task-queue.db.core :as db]
            [ring.util.response :as resp]))

(defn get-workers [request]
  (let [workers (db/get-all-workers)]
    {:status 200
     :body {:workers workers}}))

(defn create-worker [request]
  (let [worker-data (:body request)
        worker-id (db/create-worker worker-data)]
    {:status 201
     :body {:id worker-id :message "Worker created"}}))
