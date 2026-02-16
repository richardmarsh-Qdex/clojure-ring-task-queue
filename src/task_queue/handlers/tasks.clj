(ns task-queue.handlers.tasks
  (:require [task-queue.db.core :as db]
            [ring.util.response :as resp]))

(defn get-tasks [request]
  (let [tasks (db/get-all-tasks)]
    {:status 200
     :body {:tasks tasks}}))

(defn create-task [request]
  (let [task-data (:body request)
        task-id (db/create-task task-data)]
    {:status 201
     :body {:id task-id :message "Task created"}}))

(defn get-task [id]
  (if-let [task (db/get-task-by-id id)]
    {:status 200 :body task}
    {:status 404 :body {:error "Task not found"}}))

(defn update-task [id request]
  (let [task-data (:body request)]
    (if (db/update-task id task-data)
      {:status 200 :body {:message "Task updated"}}
      {:status 404 :body {:error "Task not found"}})))

(defn delete-task [id]
  (if (db/delete-task id)
    {:status 200 :body {:message "Task deleted"}}
    {:status 404 :body {:error "Task not found"}}))
