// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser;

import cofh.shade.com.typesafe.config.ConfigOrigin;
import javax.annotation.Nonnull;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;

public interface IGeneratorParser
{
    @Nonnull
    WorldGenerator parseGenerator(final String p0, final Config p1, final Logger p2, final List<WeightedBlock> p3, final List<WeightedBlock> p4) throws InvalidGeneratorException;
    
    String[] getRequiredFields();
    
    default boolean isMeta() {
        return false;
    }
    
    public static class InvalidGeneratorException extends Exception
    {
        private final ConfigOrigin origin;
        
        public InvalidGeneratorException(final String cause, final ConfigOrigin origin) {
            super(cause);
            this.origin = origin;
        }
        
        public ConfigOrigin origin() {
            return this.origin;
        }
        
        public InvalidGeneratorException causedBy(final Throwable cause) {
            this.initCause(cause);
            return this;
        }
    }
}
