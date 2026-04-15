// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal;

import de.keksuccino.konkrete.json.jsonpath.spi.cache.Cache;
import java.util.Arrays;
import de.keksuccino.konkrete.json.jsonpath.spi.cache.CacheProvider;
import de.keksuccino.konkrete.json.jsonpath.MapFunction;
import de.keksuccino.konkrete.json.jsonpath.Option;
import java.util.List;
import de.keksuccino.konkrete.json.jsonpath.EvaluationListener;
import de.keksuccino.konkrete.json.jsonpath.ReadContext;
import de.keksuccino.konkrete.json.jsonpath.TypeRef;
import de.keksuccino.konkrete.json.jsonpath.JsonPath;
import de.keksuccino.konkrete.json.jsonpath.Predicate;
import de.keksuccino.konkrete.json.jsonpath.Configuration;
import de.keksuccino.konkrete.json.jsonpath.DocumentContext;

public class JsonContext implements DocumentContext
{
    private final Configuration configuration;
    private final Object json;
    
    JsonContext(final Object json, final Configuration configuration) {
        Utils.notNull(json, "json can not be null");
        Utils.notNull(configuration, "configuration can not be null");
        this.configuration = configuration;
        this.json = json;
    }
    
    @Override
    public Configuration configuration() {
        return this.configuration;
    }
    
    @Override
    public Object json() {
        return this.json;
    }
    
    @Override
    public String jsonString() {
        return this.configuration.jsonProvider().toJson(this.json);
    }
    
    @Override
    public <T> T read(final String path, final Predicate... filters) {
        Utils.notEmpty(path, "path can not be null or empty");
        return this.read(this.pathFromCache(path, filters));
    }
    
    @Override
    public <T> T read(final String path, final Class<T> type, final Predicate... filters) {
        return this.convert(this.read(path, filters), type, this.configuration);
    }
    
    @Override
    public <T> T read(final JsonPath path) {
        Utils.notNull(path, "path can not be null");
        return path.read(this.json, this.configuration);
    }
    
    @Override
    public <T> T read(final JsonPath path, final Class<T> type) {
        return this.convert(this.read(path), type, this.configuration);
    }
    
    @Override
    public <T> T read(final JsonPath path, final TypeRef<T> type) {
        return this.convert(this.read(path), type, this.configuration);
    }
    
    @Override
    public <T> T read(final String path, final TypeRef<T> type) {
        return this.convert(this.read(path, new Predicate[0]), type, this.configuration);
    }
    
    @Override
    public ReadContext limit(final int maxResults) {
        return this.withListeners(new LimitingEvaluationListener(maxResults));
    }
    
    @Override
    public ReadContext withListeners(final EvaluationListener... listener) {
        return new JsonContext(this.json, this.configuration.setEvaluationListeners(listener));
    }
    
    private <T> T convert(final Object obj, final Class<T> targetType, final Configuration configuration) {
        return configuration.mappingProvider().map(obj, targetType, configuration);
    }
    
    private <T> T convert(final Object obj, final TypeRef<T> targetType, final Configuration configuration) {
        return configuration.mappingProvider().map(obj, targetType, configuration);
    }
    
    @Override
    public DocumentContext set(final String path, final Object newValue, final Predicate... filters) {
        return this.set(this.pathFromCache(path, filters), newValue);
    }
    
    @Override
    public DocumentContext set(final JsonPath path, final Object newValue) {
        final List<String> modified = path.set(this.json, newValue, this.configuration.addOptions(Option.AS_PATH_LIST));
        return this;
    }
    
    @Override
    public DocumentContext map(final String path, final MapFunction mapFunction, final Predicate... filters) {
        this.map(this.pathFromCache(path, filters), mapFunction);
        return this;
    }
    
    @Override
    public DocumentContext map(final JsonPath path, final MapFunction mapFunction) {
        final Object obj = path.map(this.json, mapFunction, this.configuration);
        return (obj == null) ? null : this;
    }
    
    @Override
    public DocumentContext delete(final String path, final Predicate... filters) {
        return this.delete(this.pathFromCache(path, filters));
    }
    
    @Override
    public DocumentContext delete(final JsonPath path) {
        final List<String> modified = path.delete(this.json, this.configuration.addOptions(Option.AS_PATH_LIST));
        return this;
    }
    
    @Override
    public DocumentContext add(final String path, final Object value, final Predicate... filters) {
        return this.add(this.pathFromCache(path, filters), value);
    }
    
    @Override
    public DocumentContext add(final JsonPath path, final Object value) {
        final List<String> modified = path.add(this.json, value, this.configuration.addOptions(Option.AS_PATH_LIST));
        return this;
    }
    
    @Override
    public DocumentContext put(final String path, final String key, final Object value, final Predicate... filters) {
        return this.put(this.pathFromCache(path, filters), key, value);
    }
    
    @Override
    public DocumentContext renameKey(final String path, final String oldKeyName, final String newKeyName, final Predicate... filters) {
        return this.renameKey(this.pathFromCache(path, filters), oldKeyName, newKeyName);
    }
    
    @Override
    public DocumentContext renameKey(final JsonPath path, final String oldKeyName, final String newKeyName) {
        final List<String> modified = path.renameKey(this.json, oldKeyName, newKeyName, this.configuration.addOptions(Option.AS_PATH_LIST));
        return this;
    }
    
    @Override
    public DocumentContext put(final JsonPath path, final String key, final Object value) {
        final List<String> modified = path.put(this.json, key, value, this.configuration.addOptions(Option.AS_PATH_LIST));
        return this;
    }
    
    private JsonPath pathFromCache(final String path, final Predicate[] filters) {
        final Cache cache = CacheProvider.getCache();
        final String cacheKey = (filters == null || filters.length == 0) ? path : Utils.concat(path, Arrays.toString(filters));
        JsonPath jsonPath = cache.get(cacheKey);
        if (jsonPath == null) {
            jsonPath = JsonPath.compile(path, filters);
            cache.put(cacheKey, jsonPath);
        }
        return jsonPath;
    }
    
    private static final class LimitingEvaluationListener implements EvaluationListener
    {
        final int limit;
        
        private LimitingEvaluationListener(final int limit) {
            this.limit = limit;
        }
        
        @Override
        public EvaluationContinuation resultFound(final FoundResult found) {
            if (found.index() == this.limit - 1) {
                return EvaluationContinuation.ABORT;
            }
            return EvaluationContinuation.CONTINUE;
        }
    }
}
