package view.menu;

import common.MsgStrings;
import controller.menu.Controller;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import view.CoinScoreInfo;
import view.GenericView;

/**
 * Create a concrete end game view. Extends a GenericView.
 */
public class EndGameView extends GenericView {

    private static final Double ROWS = 3.0;
    private final CoinScoreInfo info;

    /**
     * EndGameView constructor.
     * 
     * @param c : EndGame controller
     */
    public EndGameView(final Controller c) {
        super(c);
        final GridPane pane = new GridPane();
        super.init(pane, 80.0, 180.0, 0.0, 0.0);

        final RowConstraints title = new RowConstraints();
        title.setPercentHeight(super.getDimension().getHeight() / ROWS);
        final RowConstraints infoRow = new RowConstraints();
        infoRow.setPercentHeight(super.getDimension().getHeight() / ROWS);
        final RowConstraints options = new RowConstraints();
        options.setPercentHeight(super.getDimension().getHeight() / ROWS);
        pane.getRowConstraints().addAll(title, options);

        final VBox optionBtn = new VBox();
        final Label endLabel = new Label(MsgStrings.END_GAME);
        endLabel.setId("title");
        info = new CoinScoreInfo();
        final Button menuButton = new MsgEventButton(this, MsgStrings.MENU).getButton();
        final Button restartBtn = new MsgEventButton(this, MsgStrings.RESTART).getButton();

        optionBtn.getChildren().addAll(restartBtn, menuButton);

        int i = 0;
        pane.add(endLabel, 0, i++);
        pane.add(info.getHBox(), 0, i++);
        pane.add(optionBtn, 0, i++);
    }

    /**
     * Method to get the instance with score and coin information.
     * 
     * @return the coinScoreInfoView
     */
    public CoinScoreInfo getInfo() {
        return info;
    }

}
