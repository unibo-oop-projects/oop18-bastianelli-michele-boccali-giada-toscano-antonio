package model.components;

import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;

public interface IComponentSet<T> {

	public <C extends T> void remove(Class<C> type);
	
	public void remove(T component);
	
	public void add(T component);
	
	public void clear();
	
	public <C extends T> C getComponent(Class<C> type);
	
	public <C extends T> boolean isPresent(Class<C> type);
	
	public <C extends T> Set<Class<C>> getAllComponents();
	
	public Stream <T> stream();

	public void forEach(Consumer<T> action);
	
	
}
