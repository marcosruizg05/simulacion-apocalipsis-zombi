package interfaz;

import simulacion.Entorno;
import simulacion.Humano;
import simulacion.Logs;
import simulacion.Tunel;
import simulacion.Zombie;
import java.util.List;
import java.util.concurrent.Semaphore;
import javax.swing.JTextArea;

/**
 *
 * @author javir
 */
public class Interfaz extends javax.swing.JPanel {

    /**
     * Creates new form Interfaz
     */
    private Entorno entorno;

    // Constructores
    public Interfaz() {
        initComponents();
    }

    public Interfaz(Entorno entorno) {
        this.entorno = entorno;
        initComponents(); // Inicializa los componentes gráficos

        // Inicia todos los temporizadores que actualizan las distintas zonas cada 500ms
        iniciarActualizadorZonaComun();
        iniciarActualizadorComedor();
        iniciarActualizadorDescanso();
        iniciarActualizadoresTuneles();
        iniciarActualizadoresEntradaRefugio();
        iniciarActualizadorZonasInseguras();
        iniciarActualizadorZombisZonas();
        iniciarActualizadorComida();
        iniciarActualizadorZonasPaso();
    }

    public void actualizarZonaComunGUI() {
        if (entorno.isPausado()) {
            return; // Si está pausado, no actualiza
        }
        List<Humano> humanos = entorno.getZonaRefugio().getZonaComun().getHumanos();
        StringBuilder sb = new StringBuilder();

        for (Humano h : humanos) {
            if (h.isVivo()) {
                sb.append(h.getHumanoId()).append("\n"); // Añade el ID del humano si está vivo
            }
        }

        jTextAreaZonaComun.setText(sb.toString()); // Actualiza el área de texto
    }

    private void iniciarActualizadorZonaComun() {
        new javax.swing.Timer(500, e -> {
            actualizarZonaComunGUI();
        }).start();
    }

    public void actualizarComedorGUI() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        List<Humano> humanos = entorno.getZonaRefugio().getComedor().getHumanosEnComedor();

        StringBuilder sb = new StringBuilder();
        for (Humano h : humanos) {
            if (h.isVivo()) {
                sb.append(h.getHumanoId()).append("\n");
            }
        }

        jTextAreaComedor.setText(sb.toString());
    }

    private void iniciarActualizadorComedor() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        new javax.swing.Timer(500, e -> {
            actualizarComedorGUI();
        }).start();
    }

    public void actualizarDescansoGUI() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        List<Humano> humanos = entorno.getZonaRefugio().getDescanso().getHumanosEnDescanso();

        StringBuilder sb = new StringBuilder();
        for (Humano h : humanos) {
            if (h.isVivo()) {
                sb.append(h.getHumanoId()).append("\n");
            }
        }

        jTextAreaDescanso.setText(sb.toString());
    }

    private void iniciarActualizadorDescanso() {
        new javax.swing.Timer(500, e -> {
            actualizarDescansoGUI();
        }).start();
    }

    public void actualizarEntradaInsegura1() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarColaTunel(entorno.getTunel(0), jTextAreaEntradaInsegura1);
    }

    public void actualizarEntradaInsegura2() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarColaTunel(entorno.getTunel(1), jTextAreaEntradaInsegura2);
    }

    public void actualizarEntradaInsegura3() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarColaTunel(entorno.getTunel(2), jTextAreaEntradaInsegura3);
    }

    public void actualizarEntradaInsegura4() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarColaTunel(entorno.getTunel(3), jTextAreaEntradaInsegura4);
    }

// Método genérico para evitar repetir lógica
    private void actualizarColaTunel(Tunel tunel, JTextArea textArea) {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        List<Humano> humanos = tunel.getHumanosEsperandoSalida();

        StringBuilder sb = new StringBuilder();
        for (Humano h : humanos) {
            sb.append(h.getHumanoId()).append("\n");
        }

        textArea.setText(sb.toString());
    }

    private void iniciarActualizadoresTuneles() {
        new javax.swing.Timer(500, e -> actualizarEntradaInsegura1()).start();
        new javax.swing.Timer(500, e -> actualizarEntradaInsegura2()).start();
        new javax.swing.Timer(500, e -> actualizarEntradaInsegura3()).start();
        new javax.swing.Timer(500, e -> actualizarEntradaInsegura4()).start();
    }

    public void actualizarEntradaRefugio1() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarColaEntrada(entorno.getTunel(0), jTextAreaEntradaRefugio1);
    }

    public void actualizarEntradaRefugio2() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarColaEntrada(entorno.getTunel(1), jTextAreaEntradaRefugio2);
    }

    public void actualizarEntradaRefugio3() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarColaEntrada(entorno.getTunel(2), jTextAreaEntradaRefugio3);
    }

    public void actualizarEntradaRefugio4() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarColaEntrada(entorno.getTunel(3), jTextAreaEntradaRefugio4);
    }

    private void actualizarColaEntrada(Tunel tunel, JTextArea textArea) {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        List<Humano> humanos = tunel.getHumanosEsperandoEntrada();
        StringBuilder sb = new StringBuilder();
        for (Humano h : humanos) {
            sb.append(h.getHumanoId()).append("\n");
        }
        textArea.setText(sb.toString());
    }

    private void iniciarActualizadoresEntradaRefugio() {
        new javax.swing.Timer(500, e -> actualizarEntradaRefugio1()).start();
        new javax.swing.Timer(500, e -> actualizarEntradaRefugio2()).start();
        new javax.swing.Timer(500, e -> actualizarEntradaRefugio3()).start();
        new javax.swing.Timer(500, e -> actualizarEntradaRefugio4()).start();
    }

    private void actualizarZonaInsegura(List<Humano> humanos, JTextArea textArea) {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        StringBuilder sb = new StringBuilder();
        for (Humano h : humanos) {
            sb.append(h.getHumanoId()).append("\n");
        }
        textArea.setText(sb.toString());
    }

    public void actualizarZonaInsegura1() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZonaInsegura(entorno.getZonaRiesgo().getHumanosEnZona(0), jTextAreaInsegura1);
    }

    public void actualizarZonaInsegura2() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZonaInsegura(entorno.getZonaRiesgo().getHumanosEnZona(1), jTextAreaInsegura2);
    }

    public void actualizarZonaInsegura3() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZonaInsegura(entorno.getZonaRiesgo().getHumanosEnZona(2), jTextAreaInsegura3);
    }

    public void actualizarZonaInsegura4() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZonaInsegura(entorno.getZonaRiesgo().getHumanosEnZona(3), jTextAreaInsegura4);
    }

    private void iniciarActualizadorZonasInseguras() {
        new javax.swing.Timer(500, e -> {
            actualizarZonaInsegura1();
            actualizarZonaInsegura2();
            actualizarZonaInsegura3();
            actualizarZonaInsegura4();
        }).start();
    }

    private void actualizarZombisZona(List<Zombie> zombis, JTextArea textArea) {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        StringBuilder sb = new StringBuilder();
        for (Zombie z : zombis) {
            sb.append(z.getZombieId()).append("\n");
        }
        textArea.setText(sb.toString());
    }

    public void actualizarZombisZona1() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZombisZona(entorno.getZonaRiesgo().getZombisEnZona(0), jTextAreaZombi1);
    }

    public void actualizarZombisZona2() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZombisZona(entorno.getZonaRiesgo().getZombisEnZona(1), jTextAreaZombi2);
    }

    public void actualizarZombisZona3() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZombisZona(entorno.getZonaRiesgo().getZombisEnZona(2), jTextAreaZombi3);
    }

    public void actualizarZombisZona4() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZombisZona(entorno.getZonaRiesgo().getZombisEnZona(3), jTextAreaZombi4);
    }

    private void iniciarActualizadorZombisZonas() {
        new javax.swing.Timer(500, e -> {
            actualizarZombisZona1();
            actualizarZombisZona2();
            actualizarZombisZona3();
            actualizarZombisZona4();
        }).start();
    }

    public void actualizarCantidadComida() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }

        Semaphore cantidad = entorno.getZonaRefugio().getComedor().getComidaDisponible();
        int cantidadDisponible = cantidad.availablePermits();
        jTextAreaComida.setText(String.valueOf(cantidadDisponible));
    }

    private void iniciarActualizadorComida() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        new javax.swing.Timer(500, e -> {
            actualizarCantidadComida();
        }).start();
    }

    public void actualizarPaso1() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZonaPaso(entorno.getTunel(0).getCruzando(), jTextAreaPaso1);
    }

    public void actualizarPaso2() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZonaPaso(entorno.getTunel(1).getCruzando(), jTextAreaPaso2);
    }

    public void actualizarPaso3() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZonaPaso(entorno.getTunel(2).getCruzando(), jTextAreaPaso3);
    }

    public void actualizarPaso4() {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        actualizarZonaPaso(entorno.getTunel(3).getCruzando(), jTextAreaPaso4);
    }

// Método genérico
    private void actualizarZonaPaso(Humano h, JTextArea textArea) {
        if (entorno.isPausado()) {
            return; // No actualizo mientras el entorno esté pausado
        }
        if (h != null) {
            textArea.setText(h.getHumanoId());
        } else {
            textArea.setText("");
        }
    }

    private void iniciarActualizadorZonasPaso() {
        new javax.swing.Timer(200, e -> {
            actualizarPaso1();
            actualizarPaso2();
            actualizarPaso3();
            actualizarPaso4();
        }).start();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane20 = new javax.swing.JScrollPane();
        jTextArea4 = new javax.swing.JTextArea();
        jPanelDescanso = new javax.swing.JPanel();
        jLabelDescanso = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextAreaDescanso = new javax.swing.JTextArea();
        jPanelComedor = new javax.swing.JPanel();
        jLabelComedor = new javax.swing.JLabel();
        jLabelComida = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextAreaComida = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTextAreaComedor = new javax.swing.JTextArea();
        jPanelZonaComun = new javax.swing.JPanel();
        jLabelComun = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextAreaZonaComun = new javax.swing.JTextArea();
        jSeparator2 = new javax.swing.JSeparator();
        jLabelRefugio = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel7 = new javax.swing.JLabel();
        jPanelTunel1 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTextAreaPaso1 = new javax.swing.JTextArea();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTextAreaEntradaInsegura1 = new javax.swing.JTextArea();
        jScrollPane7 = new javax.swing.JScrollPane();
        jTextAreaEntradaRefugio1 = new javax.swing.JTextArea();
        jPanelTunel2 = new javax.swing.JPanel();
        jScrollPane8 = new javax.swing.JScrollPane();
        jTextAreaEntradaRefugio2 = new javax.swing.JTextArea();
        jScrollPane9 = new javax.swing.JScrollPane();
        jTextAreaEntradaInsegura2 = new javax.swing.JTextArea();
        jScrollPane10 = new javax.swing.JScrollPane();
        jTextAreaPaso2 = new javax.swing.JTextArea();
        jPanelTunel3 = new javax.swing.JPanel();
        jScrollPane11 = new javax.swing.JScrollPane();
        jTextAreaPaso3 = new javax.swing.JTextArea();
        jScrollPane12 = new javax.swing.JScrollPane();
        jTextAreaEntradaInsegura3 = new javax.swing.JTextArea();
        jScrollPane13 = new javax.swing.JScrollPane();
        jTextAreaEntradaRefugio3 = new javax.swing.JTextArea();
        jPanelTunel4 = new javax.swing.JPanel();
        jScrollPane14 = new javax.swing.JScrollPane();
        jTextAreaEntradaRefugio4 = new javax.swing.JTextArea();
        jScrollPane15 = new javax.swing.JScrollPane();
        jTextAreaEntradaInsegura4 = new javax.swing.JTextArea();
        jScrollPane16 = new javax.swing.JScrollPane();
        jTextAreaPaso4 = new javax.swing.JTextArea();
        jPanelInsegura1 = new javax.swing.JPanel();
        jScrollPane17 = new javax.swing.JScrollPane();
        jTextAreaInsegura1 = new javax.swing.JTextArea();
        jScrollPane18 = new javax.swing.JScrollPane();
        jTextAreaZombi1 = new javax.swing.JTextArea();
        jPanelInsegura2 = new javax.swing.JPanel();
        jScrollPane19 = new javax.swing.JScrollPane();
        jTextAreaZombi2 = new javax.swing.JTextArea();
        jScrollPane21 = new javax.swing.JScrollPane();
        jTextAreaInsegura2 = new javax.swing.JTextArea();
        jPanelInsegura3 = new javax.swing.JPanel();
        jScrollPane22 = new javax.swing.JScrollPane();
        jTextAreaZombi3 = new javax.swing.JTextArea();
        jScrollPane23 = new javax.swing.JScrollPane();
        jTextAreaInsegura3 = new javax.swing.JTextArea();
        jPanelInsegura4 = new javax.swing.JPanel();
        jScrollPane24 = new javax.swing.JScrollPane();
        jTextAreaZombi4 = new javax.swing.JTextArea();
        jScrollPane25 = new javax.swing.JScrollPane();
        jTextAreaInsegura4 = new javax.swing.JTextArea();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jButtonParar = new javax.swing.JButton();
        jButtonReanudar = new javax.swing.JButton();

        jTextArea4.setColumns(20);
        jTextArea4.setRows(5);
        jScrollPane20.setViewportView(jTextArea4);

        setBackground(new java.awt.Color(255, 255, 255));

        jPanelDescanso.setBackground(new java.awt.Color(204, 204, 255));
        jPanelDescanso.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabelDescanso.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelDescanso.setText("Descanso");

        jTextAreaDescanso.setColumns(20);
        jTextAreaDescanso.setRows(5);
        jTextAreaDescanso.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane1.setViewportView(jTextAreaDescanso);

        javax.swing.GroupLayout jPanelDescansoLayout = new javax.swing.GroupLayout(jPanelDescanso);
        jPanelDescanso.setLayout(jPanelDescansoLayout);
        jPanelDescansoLayout.setHorizontalGroup(
            jPanelDescansoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDescansoLayout.createSequentialGroup()
                .addGap(99, 99, 99)
                .addComponent(jLabelDescanso)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelDescansoLayout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );
        jPanelDescansoLayout.setVerticalGroup(
            jPanelDescansoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDescansoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelDescanso)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        jPanelComedor.setBackground(new java.awt.Color(204, 204, 255));
        jPanelComedor.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabelComedor.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelComedor.setText("Comedor");

        jLabelComida.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelComida.setText("Comida");

        jScrollPane3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaComida.setColumns(20);
        jTextAreaComida.setRows(5);
        jTextAreaComida.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane3.setViewportView(jTextAreaComida);

        jScrollPane4.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane4.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaComedor.setEditable(false);
        jTextAreaComedor.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaComedor.setColumns(20);
        jTextAreaComedor.setRows(5);
        jTextAreaComedor.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane4.setViewportView(jTextAreaComedor);

        javax.swing.GroupLayout jPanelComedorLayout = new javax.swing.GroupLayout(jPanelComedor);
        jPanelComedor.setLayout(jPanelComedorLayout);
        jPanelComedorLayout.setHorizontalGroup(
            jPanelComedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelComedorLayout.createSequentialGroup()
                .addGroup(jPanelComedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelComedorLayout.createSequentialGroup()
                        .addGap(105, 105, 105)
                        .addComponent(jLabelComedor)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelComedorLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)))
                .addGroup(jPanelComedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelComida))
                .addGap(15, 15, 15))
        );
        jPanelComedorLayout.setVerticalGroup(
            jPanelComedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelComedorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelComedor)
                .addGroup(jPanelComedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelComedorLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelComida)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20))
                    .addGroup(jPanelComedorLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane4)
                        .addContainerGap())))
        );

        jPanelZonaComun.setBackground(new java.awt.Color(204, 204, 255));
        jPanelZonaComun.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanelZonaComun.setForeground(new java.awt.Color(204, 204, 255));

        jLabelComun.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelComun.setText("Zona Común");

        jTextAreaZonaComun.setEditable(false);
        jTextAreaZonaComun.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaZonaComun.setColumns(20);
        jTextAreaZonaComun.setRows(5);
        jTextAreaZonaComun.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane2.setViewportView(jTextAreaZonaComun);

        javax.swing.GroupLayout jPanelZonaComunLayout = new javax.swing.GroupLayout(jPanelZonaComun);
        jPanelZonaComun.setLayout(jPanelZonaComunLayout);
        jPanelZonaComunLayout.setHorizontalGroup(
            jPanelZonaComunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelZonaComunLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanelZonaComunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelZonaComunLayout.createSequentialGroup()
                        .addComponent(jLabelComun)
                        .addGap(88, 88, 88))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelZonaComunLayout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42))))
        );
        jPanelZonaComunLayout.setVerticalGroup(
            jPanelZonaComunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelZonaComunLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabelComun)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabelRefugio.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabelRefugio.setText("Refugio");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel6.setText("Tuneles");

        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setText("Zona Insegura");

        jPanelTunel1.setBackground(new java.awt.Color(255, 255, 204));
        jPanelTunel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanelTunel1.setPreferredSize(new java.awt.Dimension(329, 108));

        jScrollPane5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane5.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane5.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaPaso1.setEditable(false);
        jTextAreaPaso1.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaPaso1.setColumns(20);
        jTextAreaPaso1.setRows(5);
        jScrollPane5.setViewportView(jTextAreaPaso1);

        jScrollPane6.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane6.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaEntradaInsegura1.setEditable(false);
        jTextAreaEntradaInsegura1.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaEntradaInsegura1.setColumns(20);
        jTextAreaEntradaInsegura1.setRows(5);
        jTextAreaEntradaInsegura1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane6.setViewportView(jTextAreaEntradaInsegura1);

        jScrollPane7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane7.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane7.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaEntradaRefugio1.setEditable(false);
        jTextAreaEntradaRefugio1.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaEntradaRefugio1.setColumns(20);
        jTextAreaEntradaRefugio1.setRows(5);
        jScrollPane7.setViewportView(jTextAreaEntradaRefugio1);

        javax.swing.GroupLayout jPanelTunel1Layout = new javax.swing.GroupLayout(jPanelTunel1);
        jPanelTunel1.setLayout(jPanelTunel1Layout);
        jPanelTunel1Layout.setHorizontalGroup(
            jPanelTunel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelTunel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanelTunel1Layout.setVerticalGroup(
            jPanelTunel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTunel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelTunel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelTunel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );

        jPanelTunel2.setBackground(new java.awt.Color(255, 255, 204));
        jPanelTunel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jScrollPane8.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane8.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane8.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaEntradaRefugio2.setEditable(false);
        jTextAreaEntradaRefugio2.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaEntradaRefugio2.setColumns(20);
        jTextAreaEntradaRefugio2.setRows(5);
        jScrollPane8.setViewportView(jTextAreaEntradaRefugio2);

        jScrollPane9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane9.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane9.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaEntradaInsegura2.setEditable(false);
        jTextAreaEntradaInsegura2.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaEntradaInsegura2.setColumns(20);
        jTextAreaEntradaInsegura2.setRows(5);
        jScrollPane9.setViewportView(jTextAreaEntradaInsegura2);

        jScrollPane10.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane10.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane10.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaPaso2.setEditable(false);
        jTextAreaPaso2.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaPaso2.setColumns(20);
        jTextAreaPaso2.setRows(5);
        jScrollPane10.setViewportView(jTextAreaPaso2);

        javax.swing.GroupLayout jPanelTunel2Layout = new javax.swing.GroupLayout(jPanelTunel2);
        jPanelTunel2.setLayout(jPanelTunel2Layout);
        jPanelTunel2Layout.setHorizontalGroup(
            jPanelTunel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelTunel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanelTunel2Layout.setVerticalGroup(
            jPanelTunel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTunel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelTunel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelTunel2Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        jPanelTunel3.setBackground(new java.awt.Color(255, 255, 204));
        jPanelTunel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jScrollPane11.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane11.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane11.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaPaso3.setEditable(false);
        jTextAreaPaso3.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaPaso3.setColumns(20);
        jTextAreaPaso3.setRows(5);
        jScrollPane11.setViewportView(jTextAreaPaso3);

        jScrollPane12.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane12.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaEntradaInsegura3.setEditable(false);
        jTextAreaEntradaInsegura3.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaEntradaInsegura3.setColumns(20);
        jTextAreaEntradaInsegura3.setRows(5);
        jTextAreaEntradaInsegura3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane12.setViewportView(jTextAreaEntradaInsegura3);

        jScrollPane13.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane13.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane13.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaEntradaRefugio3.setEditable(false);
        jTextAreaEntradaRefugio3.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaEntradaRefugio3.setColumns(20);
        jTextAreaEntradaRefugio3.setRows(5);
        jScrollPane13.setViewportView(jTextAreaEntradaRefugio3);

        javax.swing.GroupLayout jPanelTunel3Layout = new javax.swing.GroupLayout(jPanelTunel3);
        jPanelTunel3.setLayout(jPanelTunel3Layout);
        jPanelTunel3Layout.setHorizontalGroup(
            jPanelTunel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTunel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanelTunel3Layout.setVerticalGroup(
            jPanelTunel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTunel3Layout.createSequentialGroup()
                .addGroup(jPanelTunel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelTunel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanelTunel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane13)
                            .addComponent(jScrollPane12)))
                    .addGroup(jPanelTunel3Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jPanelTunel4.setBackground(new java.awt.Color(255, 255, 204));
        jPanelTunel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jScrollPane14.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane14.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane14.setToolTipText("");
        jScrollPane14.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaEntradaRefugio4.setEditable(false);
        jTextAreaEntradaRefugio4.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaEntradaRefugio4.setColumns(20);
        jTextAreaEntradaRefugio4.setRows(5);
        jScrollPane14.setViewportView(jTextAreaEntradaRefugio4);

        jScrollPane15.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane15.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaEntradaInsegura4.setEditable(false);
        jTextAreaEntradaInsegura4.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaEntradaInsegura4.setColumns(20);
        jTextAreaEntradaInsegura4.setRows(5);
        jTextAreaEntradaInsegura4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane15.setViewportView(jTextAreaEntradaInsegura4);

        jScrollPane16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane16.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane16.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaPaso4.setEditable(false);
        jTextAreaPaso4.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaPaso4.setColumns(20);
        jTextAreaPaso4.setRows(5);
        jScrollPane16.setViewportView(jTextAreaPaso4);

        javax.swing.GroupLayout jPanelTunel4Layout = new javax.swing.GroupLayout(jPanelTunel4);
        jPanelTunel4.setLayout(jPanelTunel4Layout);
        jPanelTunel4Layout.setHorizontalGroup(
            jPanelTunel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelTunel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane15, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51)
                .addComponent(jScrollPane16, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addComponent(jScrollPane14, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanelTunel4Layout.setVerticalGroup(
            jPanelTunel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelTunel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelTunel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane15)
                    .addComponent(jScrollPane14, javax.swing.GroupLayout.DEFAULT_SIZE, 94, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelTunel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane16, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31))
        );

        jPanelInsegura1.setBackground(new java.awt.Color(255, 204, 204));
        jPanelInsegura1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanelInsegura1.setPreferredSize(new java.awt.Dimension(329, 108));

        jScrollPane17.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane17.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane17.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaInsegura1.setEditable(false);
        jTextAreaInsegura1.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaInsegura1.setColumns(20);
        jTextAreaInsegura1.setRows(5);
        jScrollPane17.setViewportView(jTextAreaInsegura1);

        jScrollPane18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane18.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane18.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaZombi1.setEditable(false);
        jTextAreaZombi1.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaZombi1.setColumns(20);
        jTextAreaZombi1.setRows(5);
        jScrollPane18.setViewportView(jTextAreaZombi1);

        javax.swing.GroupLayout jPanelInsegura1Layout = new javax.swing.GroupLayout(jPanelInsegura1);
        jPanelInsegura1.setLayout(jPanelInsegura1Layout);
        jPanelInsegura1Layout.setHorizontalGroup(
            jPanelInsegura1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelInsegura1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jScrollPane17, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                .addComponent(jScrollPane18, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );
        jPanelInsegura1Layout.setVerticalGroup(
            jPanelInsegura1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelInsegura1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanelInsegura1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane18, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane17, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanelInsegura2.setBackground(new java.awt.Color(255, 204, 204));
        jPanelInsegura2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanelInsegura2.setPreferredSize(new java.awt.Dimension(329, 108));

        jScrollPane19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane19.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane19.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaZombi2.setEditable(false);
        jTextAreaZombi2.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaZombi2.setColumns(20);
        jTextAreaZombi2.setRows(5);
        jScrollPane19.setViewportView(jTextAreaZombi2);

        jScrollPane21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane21.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane21.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaInsegura2.setEditable(false);
        jTextAreaInsegura2.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaInsegura2.setColumns(20);
        jTextAreaInsegura2.setRows(5);
        jScrollPane21.setViewportView(jTextAreaInsegura2);

        javax.swing.GroupLayout jPanelInsegura2Layout = new javax.swing.GroupLayout(jPanelInsegura2);
        jPanelInsegura2.setLayout(jPanelInsegura2Layout);
        jPanelInsegura2Layout.setHorizontalGroup(
            jPanelInsegura2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelInsegura2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jScrollPane21, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                .addComponent(jScrollPane19, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );
        jPanelInsegura2Layout.setVerticalGroup(
            jPanelInsegura2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelInsegura2Layout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addGroup(jPanelInsegura2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane19, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane21, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        jPanelInsegura3.setBackground(new java.awt.Color(255, 204, 204));
        jPanelInsegura3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanelInsegura3.setPreferredSize(new java.awt.Dimension(329, 108));

        jScrollPane22.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane22.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane22.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaZombi3.setEditable(false);
        jTextAreaZombi3.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaZombi3.setColumns(20);
        jTextAreaZombi3.setRows(5);
        jScrollPane22.setViewportView(jTextAreaZombi3);

        jScrollPane23.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane23.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane23.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaInsegura3.setEditable(false);
        jTextAreaInsegura3.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaInsegura3.setColumns(20);
        jTextAreaInsegura3.setRows(5);
        jScrollPane23.setViewportView(jTextAreaInsegura3);

        javax.swing.GroupLayout jPanelInsegura3Layout = new javax.swing.GroupLayout(jPanelInsegura3);
        jPanelInsegura3.setLayout(jPanelInsegura3Layout);
        jPanelInsegura3Layout.setHorizontalGroup(
            jPanelInsegura3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelInsegura3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jScrollPane23, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                .addComponent(jScrollPane22, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );
        jPanelInsegura3Layout.setVerticalGroup(
            jPanelInsegura3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelInsegura3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanelInsegura3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane23, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane22, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jPanelInsegura4.setBackground(new java.awt.Color(255, 204, 204));
        jPanelInsegura4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanelInsegura4.setPreferredSize(new java.awt.Dimension(329, 108));

        jScrollPane24.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane24.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane24.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane24.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaZombi4.setEditable(false);
        jTextAreaZombi4.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaZombi4.setColumns(20);
        jTextAreaZombi4.setRows(5);
        jScrollPane24.setViewportView(jTextAreaZombi4);

        jScrollPane25.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane25.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane25.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jTextAreaInsegura4.setEditable(false);
        jTextAreaInsegura4.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaInsegura4.setColumns(20);
        jTextAreaInsegura4.setRows(5);
        jScrollPane25.setViewportView(jTextAreaInsegura4);

        javax.swing.GroupLayout jPanelInsegura4Layout = new javax.swing.GroupLayout(jPanelInsegura4);
        jPanelInsegura4.setLayout(jPanelInsegura4Layout);
        jPanelInsegura4Layout.setHorizontalGroup(
            jPanelInsegura4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelInsegura4Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jScrollPane25, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                .addComponent(jScrollPane24, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );
        jPanelInsegura4Layout.setVerticalGroup(
            jPanelInsegura4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelInsegura4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanelInsegura4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane25, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane24, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));

        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));

        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));

        jButtonParar.setText("Parar");
        jButtonParar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jButtonParar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonPararActionPerformed(evt);
            }
        });

        jButtonReanudar.setText("Reanudar");
        jButtonReanudar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jButtonReanudar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonReanudarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanelZonaComun, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanelComedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanelDescanso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jSeparator5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(101, 101, 101)
                            .addComponent(jLabelRefugio))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(jButtonParar, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(62, 62, 62)
                        .addComponent(jButtonReanudar, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(123, 123, 123)
                                .addComponent(jLabel6))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanelTunel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jPanelTunel1, javax.swing.GroupLayout.DEFAULT_SIZE, 339, Short.MAX_VALUE)
                                    .addComponent(jPanelTunel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jPanelTunel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jPanelInsegura1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jPanelInsegura2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jPanelInsegura3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jPanelInsegura4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel7)
                                .addGap(96, 96, 96))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jSeparator3)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonParar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonReanudar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSeparator5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanelInsegura1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanelInsegura2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanelInsegura3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanelInsegura4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabelRefugio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanelDescanso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanelComedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanelZonaComun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanelTunel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanelTunel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanelTunel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanelTunel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonPararActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPararActionPerformed
        if (entorno != null) {
            entorno.pausar();
            System.out.println(" Simulación pausada.");
            Logs.getInstance().log("SIMULACIÓN PARADA");
        }
    }//GEN-LAST:event_jButtonPararActionPerformed

    private void jButtonReanudarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonReanudarActionPerformed
        if (entorno != null) {
            entorno.reanudar();
            System.out.println("Simulación reanudada.");
            Logs.getInstance().log("SIMULACIÓN REANUDADA");
        }
    }//GEN-LAST:event_jButtonReanudarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonParar;
    private javax.swing.JButton jButtonReanudar;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabelComedor;
    private javax.swing.JLabel jLabelComida;
    private javax.swing.JLabel jLabelComun;
    private javax.swing.JLabel jLabelDescanso;
    private javax.swing.JLabel jLabelRefugio;
    private javax.swing.JPanel jPanelComedor;
    private javax.swing.JPanel jPanelDescanso;
    private javax.swing.JPanel jPanelInsegura1;
    private javax.swing.JPanel jPanelInsegura2;
    private javax.swing.JPanel jPanelInsegura3;
    private javax.swing.JPanel jPanelInsegura4;
    private javax.swing.JPanel jPanelTunel1;
    private javax.swing.JPanel jPanelTunel2;
    private javax.swing.JPanel jPanelTunel3;
    private javax.swing.JPanel jPanelTunel4;
    private javax.swing.JPanel jPanelZonaComun;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane14;
    private javax.swing.JScrollPane jScrollPane15;
    private javax.swing.JScrollPane jScrollPane16;
    private javax.swing.JScrollPane jScrollPane17;
    private javax.swing.JScrollPane jScrollPane18;
    private javax.swing.JScrollPane jScrollPane19;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane20;
    private javax.swing.JScrollPane jScrollPane21;
    private javax.swing.JScrollPane jScrollPane22;
    private javax.swing.JScrollPane jScrollPane23;
    private javax.swing.JScrollPane jScrollPane24;
    private javax.swing.JScrollPane jScrollPane25;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JTextArea jTextArea4;
    private javax.swing.JTextArea jTextAreaComedor;
    private javax.swing.JTextArea jTextAreaComida;
    private javax.swing.JTextArea jTextAreaDescanso;
    private javax.swing.JTextArea jTextAreaEntradaInsegura1;
    private javax.swing.JTextArea jTextAreaEntradaInsegura2;
    private javax.swing.JTextArea jTextAreaEntradaInsegura3;
    private javax.swing.JTextArea jTextAreaEntradaInsegura4;
    private javax.swing.JTextArea jTextAreaEntradaRefugio1;
    private javax.swing.JTextArea jTextAreaEntradaRefugio2;
    private javax.swing.JTextArea jTextAreaEntradaRefugio3;
    private javax.swing.JTextArea jTextAreaEntradaRefugio4;
    private javax.swing.JTextArea jTextAreaInsegura1;
    private javax.swing.JTextArea jTextAreaInsegura2;
    private javax.swing.JTextArea jTextAreaInsegura3;
    private javax.swing.JTextArea jTextAreaInsegura4;
    private javax.swing.JTextArea jTextAreaPaso1;
    private javax.swing.JTextArea jTextAreaPaso2;
    private javax.swing.JTextArea jTextAreaPaso3;
    private javax.swing.JTextArea jTextAreaPaso4;
    private javax.swing.JTextArea jTextAreaZombi1;
    private javax.swing.JTextArea jTextAreaZombi2;
    private javax.swing.JTextArea jTextAreaZombi3;
    private javax.swing.JTextArea jTextAreaZombi4;
    private javax.swing.JTextArea jTextAreaZonaComun;
    // End of variables declaration//GEN-END:variables
}
