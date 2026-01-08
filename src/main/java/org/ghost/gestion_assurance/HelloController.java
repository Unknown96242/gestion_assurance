package org.ghost.gestion_assurance;

import com.jfoenix.controls.JFXSnackbar;
import com.jfoenix.controls.JFXSnackbarLayout;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.util.Duration;
import org.ghost.gestion_assurance.composants.Toast;
import org.ghost.gestion_assurance.dao.AssuranceDao;
import org.ghost.gestion_assurance.entity.Assurance;

import javax.swing.*;
import java.awt.*;
import java.awt.Label;
import java.net.URL;
import java.util.ResourceBundle;


public class HelloController extends Component implements Initializable {
    private Assurance assuranceActuelle = new Assurance();
    private AssuranceDao assuranceDao;
    private Toast toast;



    @FXML
    private BorderPane pane;

    private JFXSnackbar snackbar;

    @FXML
    private Button add_btn;

    @FXML
    private TableView<Assurance> affichageInfo_tab;

    @FXML
    private Button clear_btn;

    @FXML
    private Button delete_btn;

    @FXML
    private TableColumn<?, ?> id_cln;

    @FXML
    private TableColumn<?, ?> montant_cln;

    @FXML
    private TextField montant_tf;

    @FXML
    private TableColumn<?, ?> nomClient_cln;

    @FXML
    private TextField nomClient_tf;

    @FXML
    private TableColumn<?, ?> numero_cln;

    @FXML
    private Button update_btn;

    public HelloController() {this.assuranceDao = new AssuranceDao();}

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        //initialiser le toast et le snackbar
        snackbar = new JFXSnackbar(pane);
        snackbar.setPrefWidth(750);

        toast = new Toast(snackbar);
        initialiseTable();


        //Coller un event au tableau pour ecouter en temps reel le changement de selection
        affichageInfo_tab.getSelectionModel().selectedItemProperty().addListener(
                (observable, ancienneValeur, nouvelleValeur) -> {
                    // Appelee a chaque changement de selection
                    if (nouvelleValeur != null) {
                        //Nouvelle ligne valide selectionnee
                        System.out.println("Ligne selectionnee : " + nouvelleValeur);
                        selection(nouvelleValeur);

                    }
                }
        );



    }

    void initialiseTable(){
        ObservableList<Assurance> assurances = assuranceDao.findAll();
        id_cln.setCellValueFactory(new PropertyValueFactory<>("id"));
        numero_cln.setCellValueFactory(new PropertyValueFactory<>("numeroContrat"));
        nomClient_cln.setCellValueFactory(new PropertyValueFactory<>("nomClient"));
        montant_cln.setCellValueFactory(new PropertyValueFactory<>("montantCotisation"));
        affichageInfo_tab.setItems(assurances);
    }


    @FXML
    void UpdateAssurance(ActionEvent event) {

        //Validation des donnees
        if(isNotValidate()){
//            System.out.println("Erreur lors de la saisie des donee");
            return;
        }

        String nomClient = nomClient_tf.getText().trim();
        Double montant = Double.parseDouble(montant_tf.getText().trim()) ;
        assuranceDao.update(new Assurance(nomClient, assuranceActuelle.getNumeroContrat(), montant, assuranceActuelle.getId()));
        initialiseTable();
        clearAssurance(event);
        toast.success("Mise a jour reussie");

    }

    @FXML
    void addAssurance(ActionEvent event) {
        if(isNotValidate()){
//            error("Erreur lors de la saisie des donees");
//            System.out.println("Erreur lors de la saisie des donees");
            return;
        }
        String  nomClient = nomClient_tf.getText().trim();
        Double montant =Double.parseDouble(montant_tf.getText().trim()) ;
        assuranceDao.insert(new Assurance(nomClient, montant));
        initialiseTable();
        clearAssurance(event);
        toast.success("Assurance ajoutee avec succes");
    }

    @FXML
    void clearAssurance(ActionEvent event) {
        nomClient_tf.clear();
        montant_tf.clear();
        affichageInfo_tab.getSelectionModel().clearSelection();
    }

    @FXML
    void deleteAssurance(ActionEvent event) {

        //verifier qu'une ligne a bien ete selectionee
        Assurance model = affichageInfo_tab.getSelectionModel().getSelectedItem();

        if (model == null){
            toast.warning("Aucune ligne selectionnee");
//            System.out.println("Aucune ligne selectionnee delete");
            return;
        }

        //recuperer et faire le traitement
        int id = model.getId();
        assuranceDao.delete(id);
        clearAssurance(event);
        initialiseTable();
        toast.success("Assurance supprimee avec succes");

    }

    void selection(Assurance assurance){

        //Mettre a jour l'assurance selectionnee mis en cache
        assuranceActuelle.setId(assurance.getId());
        assuranceActuelle.setNumeroContrat(assurance.getNumeroContrat());
        assuranceActuelle.setNomClient(assurance.getNomClient());
        assuranceActuelle.setMontantCotisation(assurance.getMontantCotisation());

        //Affichage sur les input
        nomClient_tf.setText(assurance.getNomClient().trim());
        montant_tf.setText(String.valueOf(assurance.getMontantCotisation()));

    }

    //Validation des input
    boolean isNotValidate(){
        boolean valide = true;
        Double montant;
        String nomClient = nomClient_tf.getText().trim();
        if (nomClient.isEmpty()){
            toast.error("Nom du client vide");
//            System.out.println("Nom du client vide");
            return valide;
        }
        try {
            montant = Double.parseDouble(montant_tf.getText().trim());
        } catch (NumberFormatException e) {
            toast.error("Montant saisi incorrect");
            return valide;
        }

        valide = false;
        return valide;

    }

}
