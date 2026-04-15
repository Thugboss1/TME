// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraft.item.ItemStack;

public interface IConfigurableTool
{
    boolean canConfigure(final ItemStack p0);
    
    ToolConfig.ToolConfigBoolean[] getBooleanOptions(final ItemStack p0);
    
    ToolConfig.ToolConfigFloat[] getFloatOptions(final ItemStack p0);
    
    void applyConfigOption(final ItemStack p0, final String p1, final Object p2);
    
    String fomatConfigName(final ItemStack p0, final ToolConfig p1);
    
    String fomatConfigDescription(final ItemStack p0, final ToolConfig p1);
    
    public abstract static class ToolConfig
    {
        public int x;
        public int y;
        public String name;
        
        protected ToolConfig(final String name, final int x, final int y) {
            this.name = name;
            this.x = x;
            this.y = y;
        }
        
        public static class ToolConfigBoolean extends ToolConfig
        {
            public boolean value;
            
            public ToolConfigBoolean(final String name, final int x, final int y, final boolean value) {
                super(name, x, y);
                this.value = value;
            }
        }
        
        public static class ToolConfigFloat extends ToolConfig
        {
            public float value;
            
            public ToolConfigFloat(final String name, final int x, final int y, final float value) {
                super(name, x, y);
                this.value = value;
            }
        }
    }
}
