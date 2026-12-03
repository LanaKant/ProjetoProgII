import controller.LaboratorioController;
import model.dao.IngredienteDAO;
import model.dao.PocaoDAO;
import model.dao.ReceitaDAO;
import service.LaboratorioService;
import view.TelaPrincipal;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) { }

            LaboratorioService service = new LaboratorioService(
                    new IngredienteDAO(), new ReceitaDAO(), new PocaoDAO());
            TelaPrincipal view = new TelaPrincipal();
            new LaboratorioController(service, view);
            view.setVisible(true);
        });
    }
}
