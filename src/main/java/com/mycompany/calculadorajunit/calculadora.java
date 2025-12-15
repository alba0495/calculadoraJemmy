
package com.mycompany.calculadorajunit;

/**
 *
 * @author Alba
 */


/**
 * Calculadora básica con operaciones combinadas .
 * Permite sumar, restar, multiplicar, dividir y borrar caracteres.
 */
public class calculadora extends javax.swing.JFrame {

    /**
    * Construye la interfaz principal de la calculadora.
    */
    public calculadora() {
        initComponents();
        
        setLocationRelativeTo(null);

    }
   
    /**
    * Inicializa los componentes gráficos (generado por NetBeans).
    */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        casilla = new javax.swing.JLabel();
        siete = new javax.swing.JButton();
        ocho = new javax.swing.JButton();
        nueve = new javax.swing.JButton();
        seis = new javax.swing.JButton();
        cinco = new javax.swing.JButton();
        cuatro = new javax.swing.JButton();
        uno = new javax.swing.JButton();
        dos = new javax.swing.JButton();
        tres = new javax.swing.JButton();
        cero = new javax.swing.JButton();
        igual = new javax.swing.JButton();
        suma = new javax.swing.JButton();
        resta = new javax.swing.JButton();
        multiplicacion = new javax.swing.JButton();
        division = new javax.swing.JButton();
        retroceder = new javax.swing.JButton();
        borrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 51, 51));

        casilla.setBackground(new java.awt.Color(255, 255, 255));
        casilla.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        casilla.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        casilla.setOpaque(true);

        siete.setBackground(new java.awt.Color(0, 0, 0));
        siete.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        siete.setForeground(new java.awt.Color(255, 255, 255));
        siete.setText("7");
        siete.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        siete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sieteActionPerformed(evt);
            }
        });

        ocho.setBackground(new java.awt.Color(0, 0, 0));
        ocho.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ocho.setForeground(new java.awt.Color(255, 255, 255));
        ocho.setText("8");
        ocho.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        ocho.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ochoActionPerformed(evt);
            }
        });

        nueve.setBackground(new java.awt.Color(0, 0, 0));
        nueve.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        nueve.setForeground(new java.awt.Color(255, 255, 255));
        nueve.setText("9");
        nueve.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        nueve.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nueveActionPerformed(evt);
            }
        });

        seis.setBackground(new java.awt.Color(0, 0, 0));
        seis.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        seis.setForeground(new java.awt.Color(255, 255, 255));
        seis.setText("6");
        seis.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        seis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seisActionPerformed(evt);
            }
        });

        cinco.setBackground(new java.awt.Color(0, 0, 0));
        cinco.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cinco.setForeground(new java.awt.Color(255, 255, 255));
        cinco.setText("5");
        cinco.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        cinco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cincoActionPerformed(evt);
            }
        });

        cuatro.setBackground(new java.awt.Color(0, 0, 0));
        cuatro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cuatro.setForeground(new java.awt.Color(255, 255, 255));
        cuatro.setText("4");
        cuatro.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        cuatro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cuatroActionPerformed(evt);
            }
        });

        uno.setBackground(new java.awt.Color(0, 0, 0));
        uno.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        uno.setForeground(new java.awt.Color(255, 255, 255));
        uno.setText("1");
        uno.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        uno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                unoActionPerformed(evt);
            }
        });

        dos.setBackground(new java.awt.Color(0, 0, 0));
        dos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        dos.setForeground(new java.awt.Color(255, 255, 255));
        dos.setText("2");
        dos.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        dos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dosActionPerformed(evt);
            }
        });

        tres.setBackground(new java.awt.Color(0, 0, 0));
        tres.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tres.setForeground(new java.awt.Color(255, 255, 255));
        tres.setText("3");
        tres.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        tres.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tresActionPerformed(evt);
            }
        });

        cero.setBackground(new java.awt.Color(0, 0, 0));
        cero.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cero.setForeground(new java.awt.Color(255, 255, 255));
        cero.setText("0");
        cero.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        cero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ceroActionPerformed(evt);
            }
        });

        igual.setBackground(new java.awt.Color(0, 0, 0));
        igual.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        igual.setForeground(new java.awt.Color(0, 153, 153));
        igual.setText("=");
        igual.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        igual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                igualActionPerformed(evt);
            }
        });

        suma.setBackground(new java.awt.Color(0, 0, 0));
        suma.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        suma.setForeground(new java.awt.Color(0, 153, 153));
        suma.setText("+");
        suma.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        suma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sumaActionPerformed(evt);
            }
        });

        resta.setBackground(new java.awt.Color(0, 0, 0));
        resta.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        resta.setForeground(new java.awt.Color(0, 153, 153));
        resta.setText("-");
        resta.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        resta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                restaActionPerformed(evt);
            }
        });

        multiplicacion.setBackground(new java.awt.Color(0, 0, 0));
        multiplicacion.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        multiplicacion.setForeground(new java.awt.Color(0, 153, 153));
        multiplicacion.setText("x");
        multiplicacion.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        multiplicacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                multiplicacionActionPerformed(evt);
            }
        });

        division.setBackground(new java.awt.Color(0, 0, 0));
        division.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        division.setForeground(new java.awt.Color(0, 153, 153));
        division.setText("/");
        division.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        division.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                divisionActionPerformed(evt);
            }
        });

        retroceder.setBackground(new java.awt.Color(0, 0, 0));
        retroceder.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        retroceder.setForeground(new java.awt.Color(0, 153, 153));
        retroceder.setText("←");
        retroceder.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        retroceder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                retrocederActionPerformed(evt);
            }
        });

        borrar.setBackground(new java.awt.Color(0, 0, 0));
        borrar.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        borrar.setForeground(new java.awt.Color(0, 153, 153));
        borrar.setText("C");
        borrar.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 102, 102)));
        borrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                borrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(56, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(casilla, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(borrar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addComponent(division, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addComponent(multiplicacion, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addComponent(retroceder, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(siete, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addComponent(ocho, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addComponent(nueve, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addComponent(resta, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(cuatro, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addComponent(cinco, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addComponent(seis, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addComponent(suma, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(uno, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(17, 17, 17)
                                        .addComponent(dos, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(17, 17, 17)
                                        .addComponent(tres, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(cero, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(16, 16, 16)
                                .addComponent(igual, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(58, 58, 58))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(casilla, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(borrar, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(division, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(multiplicacion, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(retroceder, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(siete, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ocho, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nueve, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(resta, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cuatro, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cinco, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(seis, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(suma, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(igual, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(uno, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dos, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tres, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(13, 13, 13)
                        .addComponent(cero, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(25, 25, 25))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

   /**
    * Evalúa una expresión completa respetando la prioridad de operadores.
    *
    * @param expr Expresión aritmética sin espacios.
    * @return Resultado numérico.
    */
    private double evaluarExpresion(String expresion){
        return evaluarSumaYResta(expresion);
    }
    
    /**
    * Procesa sumas y restas, resolviendo antes multiplicaciones y divisiones.
    *
    * @param expresion Expresión con + y -.
    * @return Resultado tras aplicar suma y resta.
    */
    private double evaluarSumaYResta(String expresion) {
        double resultado = 0.0;
        boolean primero = true;
        int i = 0;

        boolean esNegativo = false;
        if (expresion.startsWith("-")) {
            esNegativo = true;
            i = 1;
        }

        while (i < expresion.length()) {

            int posOperador = siguienteExpresion(expresion, i, '+', '-');

            String subExpresion;
            if (posOperador == -1) {
                subExpresion = expresion.substring(i);
            } else {
                subExpresion = expresion.substring(i, posOperador);
            }

            double valor = evaluarMultiplicacionYDivision(subExpresion);

            if (primero) {
                resultado = esNegativo ? -valor : valor;
                primero = false;
            } else {
                char operador = expresion.charAt(i - 1);
                if (operador == '+') {
                    resultado += valor;
                } else {
                    resultado -= valor;
                }
            }

            if (posOperador == -1) {
                i = expresion.length();
            } else {
                i = posOperador + 1;
            }
        }

        return resultado;
    }

    /**
    * Resuelve multiplicaciones y divisiones de izquierda a derecha.
    *
    * @param expresion Expresión con * y /.
    * @return Resultado de esa subexpresión.
    */
    private double evaluarMultiplicacionYDivision(String expresion) {
        double resultado = 1;
        boolean esPrimero = true;
        int i = 0;

        while (i < expresion.length()) {
            int posOperador = siguienteExpresion(expresion, i, '*', '/');

            String subExpresion;
            if (posOperador == -1) {
                subExpresion = expresion.substring(i);
            } else {
                subExpresion = expresion.substring(i, posOperador);
            }

            double valor = Double.parseDouble(subExpresion);

            if (esPrimero) {
                resultado = valor;
                esPrimero = false;
            } else {
                char operador = expresion.charAt(i - 1);
                if (operador == '*') {
                    resultado *= valor;
                } else {
                    resultado /= valor;
                }
            }

            if (posOperador == -1) {
                i = expresion.length();
            } else {
                i = posOperador + 1;
            }
        }

        return resultado;
    }

    /**
    * Busca el siguiente operador dentro de la cadena.
    *
    * @param expresion Cadena completa.
    * @param inicio Posición desde donde buscar.
    * @param op1 Primer operador.
    * @param op2 Segundo operador.
    * @return Índice del operador o -1 si no hay.
    */
    private int siguienteExpresion(String expresion, int inicio, char op1, char op2) {
        for (int i = inicio; i < expresion.length(); i++) {
            if (expresion.charAt(i) == op1 || expresion.charAt(i) == op2) {
                return i;
            }
        }
        return -1;
    }
    
    /** Añade el número 7 a la pantalla. */
    private void sieteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sieteActionPerformed
        this.casilla.setText(this.casilla.getText()+ "7");
    }//GEN-LAST:event_sieteActionPerformed

    /** Añade el número 8 a la pantalla. */
    private void ochoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ochoActionPerformed
        this.casilla.setText(this.casilla.getText()+ "8");
    }//GEN-LAST:event_ochoActionPerformed

    /** Añade el número 9 a la pantalla. */
    private void nueveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nueveActionPerformed
        this.casilla.setText(this.casilla.getText()+ "9");
    }//GEN-LAST:event_nueveActionPerformed

    /** Añade el número 6 a la pantalla. */
    private void seisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_seisActionPerformed
        this.casilla.setText(this.casilla.getText()+ "6");
    }//GEN-LAST:event_seisActionPerformed

    /** Añade el número 5 a la pantalla. */
    private void cincoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cincoActionPerformed
        this.casilla.setText(this.casilla.getText()+ "5");
    }//GEN-LAST:event_cincoActionPerformed

    /** Añade el número 4 a la pantalla. */
    private void cuatroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cuatroActionPerformed
        this.casilla.setText(this.casilla.getText()+ "4");
    }//GEN-LAST:event_cuatroActionPerformed

    /** Añade el número 1 a la pantalla. */
    private void unoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_unoActionPerformed
        this.casilla.setText(this.casilla.getText()+ "1");
    }//GEN-LAST:event_unoActionPerformed

    /** Añade el número 2 a la pantalla. */
    private void dosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dosActionPerformed
        this.casilla.setText(this.casilla.getText()+ "2");
    }//GEN-LAST:event_dosActionPerformed

    /** Añade el número 3 a la pantalla. */
    private void tresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tresActionPerformed
        this.casilla.setText(this.casilla.getText()+ "3");
    }//GEN-LAST:event_tresActionPerformed

    /** Añade el número 0 a la pantalla. */
    private void ceroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ceroActionPerformed
        this.casilla.setText(this.casilla.getText()+ "0");
    }//GEN-LAST:event_ceroActionPerformed

    /**
    * Evalúa la expresión mostrada en pantalla y actualiza el resultado.
    */
    private void igualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_igualActionPerformed
      
        try {
            String expr = casilla.getText();
            double resultado = evaluarExpresion(expr);
            casilla.setText(String.valueOf(resultado));
        } catch (Exception e) {
            casilla.setText("Error");
        }
        
    }//GEN-LAST:event_igualActionPerformed

    /** Añade el operador suma. */
    private void sumaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sumaActionPerformed
        casilla.setText(casilla.getText() + "+"); // añade "+" a la expresión
    }//GEN-LAST:event_sumaActionPerformed

    /** Añade el operador resta. */
    private void restaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_restaActionPerformed
        casilla.setText(casilla.getText() + "-"); // añade "-" a la expresión
    }//GEN-LAST:event_restaActionPerformed

    /** Añade el operador multiplicación. */
    private void multiplicacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_multiplicacionActionPerformed
        casilla.setText(casilla.getText() + "*"); // añade "*" a la expresión
    }//GEN-LAST:event_multiplicacionActionPerformed

    /** Añade el operador división. */
    private void divisionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_divisionActionPerformed
        casilla.setText(casilla.getText() + "/"); // añade "/" a la expresión
    }//GEN-LAST:event_divisionActionPerformed

    /**
    * Elimina el último carácter de la expresión escrita.
    */
    private void retrocederActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_retrocederActionPerformed
        String textoActual = this.casilla.getText();  // lo que esta escrito
        int longitud = textoActual.length();            // longitud de la cadena
        if (longitud > 0) {
            this.casilla.setText(textoActual.substring(0, longitud - 1));
        }
    }//GEN-LAST:event_retrocederActionPerformed

    /**
    * Limpia completamente la pantalla de la calculadora.
    */
    private void borrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_borrarActionPerformed
        this.casilla.setText("");
    }//GEN-LAST:event_borrarActionPerformed

   /**
    * Ejecuta la aplicación iniciando la calculadora.
    */
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new calculadora().setVisible(true);
            }
        });
    }

    /** Botón para borrar toda la pantalla. */
    private javax.swing.JButton borrar;
    /** Área donde se muestran las operaciones y resultados. */
    private javax.swing.JLabel casilla;
    /** Botón del número 0. */
    private javax.swing.JButton cero;
    /** Botón del número 5. */
    private javax.swing.JButton cinco;
    /** Botón del número 4. */
    private javax.swing.JButton cuatro;
    /** Botón para la operación de división. */
    private javax.swing.JButton division;
    /** Botón del número 2. */
    private javax.swing.JButton dos;
    /** Botón para calcular el resultado. */
    private javax.swing.JButton igual;
    /** Panel principal que contiene todos los elementos. */
    private javax.swing.JPanel jPanel1;
    /** Botón para la operación de multiplicación. */
    private javax.swing.JButton multiplicacion;
    /** Botón del número 9. */
    private javax.swing.JButton nueve;
    /** Botón del número 8. */
    private javax.swing.JButton ocho;
    /** Botón para la operación de resta. */
    private javax.swing.JButton resta;
    /** Botón para borrar el último carácter. */
    private javax.swing.JButton retroceder;
    /** Botón del número 6. */
    private javax.swing.JButton seis;
    /** Botón del número 7. */
    private javax.swing.JButton siete;
    /** Botón para la operación de suma. */
    private javax.swing.JButton suma;
    /** Botón del número 3. */
    private javax.swing.JButton tres;
    /** Botón del número 1. */
    private javax.swing.JButton uno;

}
