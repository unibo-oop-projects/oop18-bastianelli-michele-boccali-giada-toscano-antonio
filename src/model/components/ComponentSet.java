package model.components;

import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * A collection of entity components
 * @param <T>
 */
public interface ComponentSet<T> {

	/**
	 * Add a component into the collection
	 * @param component
	 * 			the component to be added
	 */
	public void add(T component);

	/**
	 * Remove the component according to its Class type
	 * @param type
	 * 			the component Class
	 */
	public <C extends T> void remove(Class<C> type);
	
	/**
	 * Remove the component according to its implemented interface
	 * @param component
	 * 			the implemented interface
	 */
	public <C extends T>void remove(C component);
	
	/**
	 * Remove all components from the component set
	 */
	public void clear();
	
	/**
	 * Get the component by looking for for its Class type
	 * @param type
	 * 			the the component Class
	 * @return the component
	 */
	public <C extends T> C getComponent(Class<C> type);
	
	/**
	 * Get the component by looking for its Class type
	 * @param type
	 * 			the component Class
	 * @return
	 */
	public <C extends T> boolean isPresent(Class<C> type);
	
	/**
	 * Get all the components
	 * @return	all the components from the collection
	 */
	public <C extends T> Set<Class<C>> getAllComponents();
	
	/**
	 * @return the stream of components
	 */
	public Stream <T> stream();

	/**
	 * Execute a function on each components 
	 * @param action
	 * 			the function to execute
	 */
	public void forEach(Consumer<T> action);
	
	
}
