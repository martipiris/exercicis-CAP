; Òscar Montiel Robles, Martí Piris Grau

(defn foldr [f x0 s]
  (if (empty? s) x0
      (let [[cap & cua] s]
        (f cap (foldr f x0 cua)))))

(defn flip [ff] (fn [x y] (ff y x)))

(defn bTck [succ obj]
  (letfn [(bTck' [v]
            (cond
              (empty? v)     []
              (obj (peek v)) (conj (bTck' (pop v)) (peek v))
              :else          (let [x (peek v)]
                               (recur (foldr (flip conj) (pop v) (succ x))))))]
    (fn [inicial]
      (bTck' [inicial]))))


(defn dins [[f c]]
  ;implementar
  )

(defn moviments [pos]
  ;implementar
    )

(defn obj [[actual salts final]]
  (and (= salts 3)
       (= actual final)))

(defn succ [[actual salts final]]
  (if (< salts 3)
   (for [proxima-casella (moviments actual)]
        [proxima-casella (inc salts) final])
    [])
  )

(defn pot-anar3 [inicial final]
  ((comp not empty?) ((bTck succ obj) [inicial 0 final])))