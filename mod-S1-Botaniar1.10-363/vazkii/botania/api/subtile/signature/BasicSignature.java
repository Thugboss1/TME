// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.subtile.signature;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import net.minecraft.world.World;
import vazkii.botania.api.subtile.SubTileEntity;
import vazkii.botania.api.subtile.SubTileFunctional;
import vazkii.botania.api.subtile.SubTileGenerating;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;

public class BasicSignature implements SubTileSignature
{
    private final String name;
    
    public BasicSignature(final String name) {
        this.name = name;
    }
    
    @Override
    public String getUnlocalizedNameForStack(final ItemStack stack) {
        return this.unlocalizedName("");
    }
    
    @Override
    public String getUnlocalizedLoreTextForStack(final ItemStack stack) {
        return this.unlocalizedName(".reference");
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getType() {
        final Class<? extends SubTileEntity> clazz = BotaniaAPI.getSubTileMapping(this.name);
        if (clazz == null) {
            return "uwotm8";
        }
        if (SubTileGenerating.class.isAssignableFrom(clazz)) {
            return "botania.flowerType.generating";
        }
        if (SubTileFunctional.class.isAssignableFrom(clazz)) {
            return "botania.flowerType.functional";
        }
        return "botania.flowerType.misc";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addTooltip(final ItemStack stack, final World world, final List<String> tooltip) {
        tooltip.add(TextFormatting.BLUE + I18n.func_74838_a(this.getType()));
    }
    
    private String unlocalizedName(final String end) {
        return "tile.botania:flower." + this.name + end;
    }
}
