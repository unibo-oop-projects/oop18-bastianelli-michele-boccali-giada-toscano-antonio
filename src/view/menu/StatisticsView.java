package view.menu;

import java.util.ArrayList;
import java.util.List;

import common.CommonStrings;
import common.MsgStrings;
import controller.menu.Controller;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.TilePane;
import view.GenericViewImpl;

/**
 * Create a concrete statistic view. Extends a GenericView.
 */
public class StatisticsView extends GenericViewImpl {

    private static final Double TOP = CommonStrings.WINDOW_WIDTH / 100.0 * 10;
    private static final Double BOTTOM = CommonStrings.WINDOW_WIDTH / 100.0 * 20;
    private static final Double LATERAL = 0.0;

    /**
     * StatisticView constructor.
     * 
     * @param c        : Statistic controller.
     * @param infoList : list with the info to display
     */
    public StatisticsView(final Controller c, final List<String> infoList) {
        super(c);
        final TilePane box = new TilePane();
        super.init(box, TOP, BOTTOM, LATERAL, LATERAL);

        final List<TextArea> listStat = new ArrayList<TextArea>(getStat(infoList));

        final Button menuBtn = new MsgEventButton(this, MsgStrings.MENU).getButton();

        box.getChildren().addAll(listStat);
        box.getChildren().add(menuBtn);
    }

    private List<TextArea> getStat(final List<String> infoList) {
        final List<TextArea> list = new ArrayList<>();
        infoList.forEach(e -> {
            final TextArea l = new TextArea(e);
            l.setPrefRowCount(1);
            list.add(l);
        });
        return list;
    }

}
