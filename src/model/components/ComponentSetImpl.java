package model.components;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class ComponentSetImpl<T> implements ComponentSet<T> {

	private final Map<Class<?>, T> componentSet = new LinkedHashMap<>();
	
	public ComponentSetImpl() {}
	
	@Override
	public <C extends T> void remove(Class<C> type) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public <C extends T> void remove(C component) {
		componentSet.values().remove(component);
	}

	@Override
	public void add(T component) {
		if(componentSet.containsValue(component)) {
			// componenent già presente, genera errore
		} else {
			componentSet.put(component.getClass(), component);
		}
	}

	@Override
	public void clear() {
		componentSet.clear();
	}
	
	@Override
    public Stream<T> stream() {
        return componentSet.values().stream();
    }
	
	@Override
	public <C extends T> C getComponent(Class<C> type) {
		if(componentSet.containsKey(type)) {
			return type.cast(componentSet.get(type));
		} else {
			//throw exception
		}
		return null;
	}

	@Override
	public <C extends T> boolean isPresent(Class<C> type) {
		return componentSet.containsKey(type);
	}

	@Override
	public <C extends T> Set<Class<C>> getAllComponents() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void forEach(Consumer<T> action) {
		stream().forEach(action);
	}
	
	

}
