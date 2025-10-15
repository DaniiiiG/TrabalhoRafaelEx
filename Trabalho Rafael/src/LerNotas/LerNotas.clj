(ns LerNotas.LerNotas)


(defn ler-nome [num-aluno]
  (println (str "Nome do aluno: ")) (read-line))


(defn ler-nota []
  (println "Nota:") (let [entrada (read-line)]
  (Integer/parseInt entrada)))


(defn ler-aluno []
  (let [nome (ler-nome)
       nota (ler-nota)]
  {:nome nome :nota nota}))


(defn ler-alunos [n]
  (loop [count n
  alunos []]
    (if (zero? count)
      alunos
      (let [aluno (ler-aluno ())]
      (recur (dec count) (conj alunos aluno))))))


(defn classificar-nota [nota]
  (cond
    (>= nota 90) "A"
    (>= nota 80) "B"
    (>= nota 70) "C"
    (>= nota 60) "D" :else "F"))


(defn imprimir-alunos [alunos]
  (println "\nLista de alunos e suas notas:")
  (loop [i 0
         lista alunos]
    (when (seq lista)
      (let [aluno (first lista)
            num (inc i)]
        (println "Nome do aluno" num ":" (:nome aluno))
        (println "Nota:" (:nota aluno))
        (println (:nome aluno) "- Conceito:" (classificar-nota (:nota aluno)))
        (println)
        (recur (inc i) (rest lista))))))


(defn -main []
  (println "Quantos alunos deseja inserir?")
  (let [qtd (Integer/parseInt (read-line))
  alunos (ler-alunos qtd)]
  (imprimir-alunos alunos)))
