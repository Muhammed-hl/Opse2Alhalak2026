package gui.guiFahrraederUndZubehoer;
import business.FahrradModel;
import javafx.stage.Stage;
public class FahrraederUndZubehoerControl {	
	private FahrraederUndZubehoerView
 		fahrraederUndZubehoerView;
	private FahrradModel fahrraederModel;
	public FahrraederUndZubehoerControl(Stage primaryStage){
 		this.fahrraederModel = FahrradModel.getInstance(); 		
		this.fahrraederUndZubehoerView 
		 	= new FahrraederUndZubehoerView(this, primaryStage,
			this.fahrraederModel);
	}
}


