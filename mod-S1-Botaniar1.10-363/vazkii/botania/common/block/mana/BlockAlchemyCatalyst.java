// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.mana;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.mana.IPoolOverlayProvider;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.common.block.BlockMod;

public class BlockAlchemyCatalyst extends BlockMod implements ILexiconable, IPoolOverlayProvider
{
    public BlockAlchemyCatalyst() {
        this("alchemyCatalyst");
    }
    
    public BlockAlchemyCatalyst(final String name) {
        super(Material.field_151576_e, name);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.alchemy;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getIcon(final World world, final BlockPos pos) {
        return MiscellaneousIcons.INSTANCE.alchemyCatalystOverlay;
    }
}
