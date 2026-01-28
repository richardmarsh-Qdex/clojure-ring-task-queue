(ns task-queue.middleware.auth
  (:require [ring.util.response :as resp]))

(defn wrap-auth [handler]
  (fn [request]
    (let [auth-header (get-in request [:headers "authorization"])]
      (if (or (nil? auth-header) (not (.startsWith auth-header "Bearer ")))
        (if (= (:uri request) "/")
          (handler request)
          {:status 401 :body {:error "Unauthorized"}})
        (handler request)))))
