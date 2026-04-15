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

public class BlockConjurationCatalyst extends BlockAlchemyCatalyst
{
    public BlockConjurationCatalyst() {
        super("conjurationCatalyst");
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.conjurationCatalyst;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getIcon(final World world, final BlockPos pos) {
        return MiscellaneousIcons.INSTANCE.conjurationCatalystOverlay;
    }
}
