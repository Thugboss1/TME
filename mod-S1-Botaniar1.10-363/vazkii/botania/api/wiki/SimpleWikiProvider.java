// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.wiki;

import org.apache.commons.lang3.text.WordUtils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class SimpleWikiProvider implements IWikiProvider
{
    private final String name;
    private final String urlBase;
    private final String replacement;
    private final boolean lowercase;
    
    public SimpleWikiProvider(final String name, final String urlBase) {
        this(name, urlBase, "%20");
    }
    
    public SimpleWikiProvider(final String name, final String urlBase, final boolean lowercase) {
        this(name, urlBase, "%20", lowercase);
    }
    
    public SimpleWikiProvider(final String name, final String urlBase, final String replacement) {
        this.name = name;
        this.urlBase = urlBase;
        this.replacement = replacement;
        this.lowercase = false;
    }
    
    public SimpleWikiProvider(final String name, final String urlBase, final String replacement, final boolean lowercase) {
        this.name = name;
        this.urlBase = urlBase;
        this.replacement = replacement;
        this.lowercase = lowercase;
    }
    
    @Override
    public String getBlockName(final World world, final RayTraceResult pos, final EntityPlayer player) {
        final BlockPos bPos = pos.func_178782_a();
        final IBlockState state = world.func_180495_p(bPos);
        ItemStack stack = state.func_177230_c().getPickBlock(state, pos, world, bPos, player);
        if (stack.func_190926_b()) {
            stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_180651_a(state));
        }
        if (stack.func_190926_b()) {
            return null;
        }
        final String name = stack.func_82833_r();
        if (name == null || name.isEmpty()) {
            return null;
        }
        return name;
    }
    
    @Override
    public String getWikiURL(final World world, final RayTraceResult pos, final EntityPlayer player) {
        final String name = this.getBlockName(world, pos, player);
        if (name == null) {
            return null;
        }
        if (this.lowercase) {
            return String.format(this.urlBase, name.toLowerCase().replaceAll(" ", this.replacement));
        }
        return String.format(this.urlBase, WordUtils.capitalizeFully(name).replaceAll(" ", this.replacement));
    }
    
    @Override
    public String getWikiName(final World world, final RayTraceResult pos, final EntityPlayer player) {
        return this.name;
    }
}
