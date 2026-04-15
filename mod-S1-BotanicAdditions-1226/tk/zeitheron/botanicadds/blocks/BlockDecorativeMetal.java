// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.utils.IRegisterListener;
import net.minecraft.block.Block;

public class BlockDecorativeMetal extends Block implements IRegisterListener
{
    public final String[] OD;
    
    public BlockDecorativeMetal(final String key, final String... OD) {
        super(Material.field_151573_f);
        this.OD = OD;
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149663_c(key);
        this.func_149711_c(2.5f);
        this.setHarvestLevel("pickaxe", 1);
    }
    
    public void onRegistered() {
        if (this.OD != null) {
            for (final String s : this.OD) {
                OreDictionary.registerOre(s, (Block)this);
            }
        }
    }
}
