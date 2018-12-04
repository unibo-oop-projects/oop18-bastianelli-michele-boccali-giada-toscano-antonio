package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import controller.menu.Controller;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import view.GenericView;

public class EndGameView extends GenericView {

	private static final Double ROWS = 3.0;
	
	public EndGameView(final Controller c) {
		super(c);
		final GridPane pane = new GridPane();
		super.init(pane);
		
        final RowConstraints title = new RowConstraints();
        title.setPercentHeight(super.getDimension().getHeight() / ROWS);
        final RowConstraints options = new RowConstraints();
        options.setPercentHeight(super.getDimension().getHeight() / ROWS);
        pane.getRowConstraints().addAll(title, options);
        
        //buttons
        final BackButton backBtn = new BackButton(this);
        final Button restartBtn = new Button(MsgStrings.RESTART);
        restartBtn.setOnAction(e ->	this.getController().sendMsgEvent(new MsgEvent(MsgStrings.RESTART)));
        final Label endLabel = new Label(MsgStrings.END_GAME);
        
        int i = 0;
        pane.add(endLabel, 0, i++);
        pane.add(restartBtn, 0, i++);
        pane.add(backBtn.getButton(), 0, i++);
	}
	
}
