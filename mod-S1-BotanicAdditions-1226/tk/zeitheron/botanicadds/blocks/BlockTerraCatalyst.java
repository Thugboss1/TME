// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import tk.zeitheron.botanicadds.proxy.ClientProxy;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import tk.zeitheron.botanicadds.init.LexiconBA;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import vazkii.botania.api.mana.IPoolOverlayProvider;
import vazkii.botania.api.lexicon.ILexiconable;
import net.minecraft.block.Block;

public class BlockTerraCatalyst extends Block implements ILexiconable, IPoolOverlayProvider
{
    public BlockTerraCatalyst() {
        super(Material.field_151576_e);
        this.func_149663_c("terra_catalyst");
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconBA.terra_catalyst;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getIcon(final World world, final BlockPos pos) {
        return ClientProxy.terraCatalystOverlay;
    }
}
