(ns task-queue.core
  (:require [ring.adapter.jetty :as jetty]
            [ring.middleware.json :as json]
            [ring.middleware.cors :as cors]
            [compojure.core :refer [defroutes GET POST PUT DELETE]]
            [compojure.route :as route]
            [task-queue.handlers.tasks :as tasks]
            [task-queue.handlers.workers :as workers]
            [task-queue.handlers.queue :as queue]
            [task-queue.middleware.auth :as auth]))

(defroutes app-routes
  (GET "/" [] {:status 200 :body {:message "Task Queue API"}})
  (GET "/api/tasks" [] tasks/get-tasks)
  (POST "/api/tasks" [] tasks/create-task)
  (GET "/api/tasks/:id" [id] (tasks/get-task id))
  (PUT "/api/tasks/:id" [id] (tasks/update-task id))
  (DELETE "/api/tasks/:id" [id] (tasks/delete-task id))
  (GET "/api/workers" [] workers/get-workers)
  (POST "/api/workers" [] workers/create-worker)
  (POST "/api/queue/process" [] queue/process-next)
  (POST "/api/queue/assign" [] queue/assign-task)
  (route/not-found {:status 404 :body {:error "Not found"}}))

(def app
  (-> app-routes
      (cors/wrap-cors :access-control-allow-origin [#".*"]
                      :access-control-allow-methods [:get :post :put :delete])
      (json/wrap-json-body {:keywords? true})
      json/wrap-json-response
      auth/wrap-auth))

(defn -main [& args]
  (let [port (Integer/parseInt (or (System/getenv "PORT") "3000"))]
    (jetty/run-jetty app {:port port :join? false})))
