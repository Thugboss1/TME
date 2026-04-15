// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.security;

import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import mekanism.common.tile.component.TileComponentSecurity;

public interface ISecurityTile
{
    TileComponentSecurity getSecurity();
    
    public enum SecurityMode
    {
        PUBLIC("security.public", EnumColor.BRIGHT_GREEN), 
        PRIVATE("security.private", EnumColor.RED), 
        TRUSTED("security.trusted", EnumColor.ORANGE);
        
        private String display;
        private EnumColor color;
        
        private SecurityMode(final String s, final EnumColor c) {
            this.display = s;
            this.color = c;
        }
        
        public String getDisplay() {
            return this.color + LangUtils.localize(this.display);
        }
    }
}
