package repo;

import models.Reader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReaderRepository {
    private final Map<Long, Reader> storage = new HashMap<>();

    public void save(Reader r){
        storage.put(r.getId(), r);
    }

    public Reader findById(long id){
        return storage.get(id);
    }

    public List<Reader> findAll(){
        return new ArrayList<>(storage.values());
    }
}
