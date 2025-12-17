package gui.Stadt;

import business.StadtfuehrungModel;
import javafx.stage.Stage;
import ownUtil.Observer;

public class StadttourismusControl implements Observer {

	private StadttourismusView stadttourismusView;
	private StadtfuehrungModel stadtfuehrungModel;

	public StadttourismusControl(Stage primaryStage) {
		this.stadtfuehrungModel = stadtfuehrungModel.getInstanc();
		this.stadttourismusView = new StadttourismusView(this, primaryStage, stadtfuehrungModel);
		stadtfuehrungModel.addObserver(this);
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		stadttourismusView.zeigeStadtfuehrungenAn();
	}
}
