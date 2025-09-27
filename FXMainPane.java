


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * This panel is the basic panel, inside which other panels are placed.  
 * Before beginning to implement, design the structure of your GUI in order to 
 * understand what panels go inside which ones, and what buttons or other components
 * go in which panels.  
 * @author ralexander
 *
 */
//make the main panel's layout be a VBox
public class FXMainPane extends VBox {

	//student Task #2:
	//  declare five buttons, a label, and a textfield
	//  declare two HBoxes
	private Button helloBtn, howdyBtn, chineseBtn, frenchBtn, clearBtn, exitBtn;
	private Label feedbackLbl;
	private TextField feedbackTF;
	private HBox topBox, bottomBox;
	
	
	//student Task #4:
	//  declare an instance of DataManager
	private DataManager dataManager;
	
	/**
	 * The MainPanel constructor sets up the entire GUI in this approach.  Remember to
	 * wait to add a component to its containing component until the container has
	 * been created.  This is the only constraint on the order in which the following 
	 * statements appear.
	 */
	FXMainPane() {
		//student Task #2:
		//  instantiate the buttons, label, and textfield
		//  instantiate the HBoxes
		helloBtn = new Button("Hello");
		howdyBtn = new Button("Howdy");
		chineseBtn = new Button("Chinese");
		frenchBtn = new Button("French");
		clearBtn = new Button("Clear");
		exitBtn = new Button("Exit");
		
		feedbackLbl = new Label("Feedback:");
		feedbackTF = new TextField();
		
		topBox = new HBox();
		bottomBox = new HBox();
		
		//student Task #4:
		//  instantiate the DataManager instance
		//  set margins and set alignment of the components
				
		dataManager = new DataManager();
		ButtonHandler handler = new ButtonHandler();
		
		helloBtn.setOnAction(handler);
		howdyBtn.setOnAction(handler);
		chineseBtn.setOnAction(handler);
		frenchBtn.setOnAction(handler);
		clearBtn.setOnAction(handler);
		exitBtn.setOnAction(handler);
		
		Insets btnMargin = new Insets (5);
		HBox.setMargin(helloBtn, btnMargin);
		HBox.setMargin(howdyBtn, btnMargin);
		HBox.setMargin(chineseBtn, btnMargin);
		HBox.setMargin(frenchBtn, btnMargin);
		HBox.setMargin(clearBtn, btnMargin);
		HBox.setMargin(exitBtn, btnMargin);
		
		Insets fieldMargin = new Insets(5, 10, 5, 10);
		HBox.setMargin(feedbackLbl, fieldMargin);
		HBox.setMargin(feedbackTF, fieldMargin);
		
		topBox.setAlignment(Pos.CENTER);
		bottomBox.setAlignment(Pos.CENTER);
		
			
		//student Task #3:
		//  add the label and textfield to one of the HBoxes
		//  add the buttons to the other HBox
		//  add the HBoxes to this FXMainPanel (a VBox)
		
		topBox.getChildren().addAll(helloBtn, howdyBtn, chineseBtn, frenchBtn, clearBtn, exitBtn);
		bottomBox.getChildren().addAll(feedbackLbl,feedbackTF);
		
		this.getChildren().addAll(topBox, bottomBox);
		
		
		
		
		
	}
	
	//Task #4:
		//  create a private inner class to handle the button clicks
	private class ButtonHandler implements EventHandler<ActionEvent>
	{
		@Override
		public void handle(ActionEvent event)
		{
			Object src = event.getTarget();
			
			if (src == helloBtn) {
				feedbackTF.setText(dataManager.getHello());
		} else if (src == howdyBtn) {
			feedbackTF.setText(dataManager.getHowdy());
		} else if (src == chineseBtn) {
			feedbackTF.setText(dataManager.getChinese());
		} else if (src == frenchBtn) {
			feedbackTF.setText(dataManager.getFrench());
		} else if (src == clearBtn) {
			feedbackTF.clear();
		} else if (src == exitBtn) {
			Platform.exit();
			System.exit(0);
		}
			
		
			
		}
		
		
	}
	
	
}
	
