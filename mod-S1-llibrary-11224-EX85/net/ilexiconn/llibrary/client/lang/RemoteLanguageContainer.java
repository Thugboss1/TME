// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.lang;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RemoteLanguageContainer
{
    public LangContainer[] languages;
    
    public class LangContainer
    {
        public String locale;
        public String downloadURL;
    }
}
