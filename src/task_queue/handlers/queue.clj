(ns task-queue.handlers.queue
  (:require [task-queue.db.core :as db]
            [task-queue.services.queue :as queue-service]))

(defn process-next [request]
  (if-let [task (queue-service/get-next-pending-task)]
    {:status 200 :body task}
    {:status 204 :body {:message "No pending tasks"}}))

(defn assign-task [request]
  (let [{:keys [task-id worker-id]} (:body request)]
    (if (queue-service/assign-task-to-worker task-id worker-id)
      {:status 200 :body {:message "Task assigned"}}
      {:status 400 :body {:error "Failed to assign task"}})))
