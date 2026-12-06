(ns webkit.server
    (:require [ring.adapter.jetty :as jetty]))

(defn handler [request]
      {:status 200
       :headers {"Content-Type" "text/plain; charset=utf-8"}
       :body "Clojure server is running!"})

(defn -main [& args]
      (jetty/run-jetty handler
                       {:port 8080
                        :join? true}))