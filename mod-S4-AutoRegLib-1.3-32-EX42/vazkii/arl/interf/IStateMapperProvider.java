// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.interf;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import vazkii.arl.block.property.PropertyString;

public interface IStateMapperProvider
{
    public static final PropertyString TEXTURE = new PropertyString("texture");
    
    @SideOnly(Side.CLIENT)
    IStateMapper getStateMapper();
}
