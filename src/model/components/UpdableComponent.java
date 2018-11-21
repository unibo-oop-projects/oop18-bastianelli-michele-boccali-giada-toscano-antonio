package model.components;

/**
 * A Component that has a method to update its behaviour
 */
public interface UpdableComponent extends Component {
	
	/**
	 * Update the component according to its behaviour
	 */
	public void update();
}
