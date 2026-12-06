(ns graphics.FrameUI
    (:import [javax.swing JFrame JPanel JLabel JButton]
      [java.awt FlowLayout]
      [java.awt.event ActionListener]
      [javax.swing SwingUtilities]))

(defn create-window []
      (let [frame (JFrame. "Clojure Desktop Application")
            panel (JPanel. (FlowLayout.))
            label (JLabel. "Welcome to Clojure")
            button (JButton. "Click me")]

           (.addActionListener
             button
             (reify ActionListener
                    (actionPerformed [_ event]
                                     (.setText label "Button clicked successfully!"))))

           (.add panel label)
           (.add panel button)
           (.add frame panel)

           (.setSize frame 480 200)
           (.setDefaultCloseOperation frame JFrame/EXIT_ON_CLOSE)
           (.setLocationRelativeTo frame nil)
           (.setVisible frame true)))

(defn -main [& args]
      (SwingUtilities/invokeLater
        (reify Runnable
               (run [_]
                    (create-window)))))