(ns webkit.web
    (:require [ring.adapter.jetty :as jetty]))

(defn home-page []
      "<!DOCTYPE html>
       <html lang=\"en\">
         <head>
           <meta charset=\"UTF-8\">
           <meta name=\"viewport\"
                 content=\"width=device-width, initial-scale=1.0\">
           <title>Clojure Web Application</title>
           <style>
             body {
               font-family: sans-serif;
               margin: 40px;
             }
             button {
               padding: 10px 20px;
             }
           </style>
         </head>
         <body>
           <h1>Clojure Web Application</h1>
           <p>Your web application is running.</p>
           <button onclick=\"alert('Hello from the browser!')\">
             Click me
           </button>
         </body>
       </html>")

(defn handler [request]
      {:status 200
       :headers {"Content-Type" "text/html; charset=utf-8"}
       :body (home-page)})

(defn -main [& args]
      (jetty/run-jetty handler
                       {:port 8080
                        :join? true}))