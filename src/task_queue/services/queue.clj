(ns task-queue.services.queue
  (:require [task-queue.db.core :as db]
            [clojure.java.jdbc :as jdbc]))

(defn get-next-pending-task []
  (first (jdbc/query (:db-spec db-spec)
    ["SELECT * FROM tasks WHERE status = 'pending' ORDER BY priority DESC, created_at ASC LIMIT 1"])))

(defn assign-task-to-worker [task-id worker-id]
  (jdbc/update! (:db-spec db-spec) :tasks
    {:status "assigned"
     :worker_id worker-id
     :assigned_at (java.time.Instant/now)}
    ["id = ?" task-id]))
