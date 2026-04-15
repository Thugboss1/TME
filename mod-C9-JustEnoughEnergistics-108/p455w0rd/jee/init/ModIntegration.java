// 
// Decompiled by Procyon v0.6.0
// 

package p455w0rd.jee.init;

import net.minecraftforge.fml.common.Loader;

public class ModIntegration
{
    public enum Mods
    {
        JEI("jei", "Just Enough Items");
        
        private String modid;
        private String name;
        
        private Mods(final String modidIn, final String nameIn) {
            this.modid = modidIn;
            this.name = nameIn;
        }
        
        public String getId() {
            return this.modid;
        }
        
        public String getName() {
            return this.name;
        }
        
        public boolean isLoaded() {
            return Loader.isModLoaded(this.getId());
        }
    }
}
