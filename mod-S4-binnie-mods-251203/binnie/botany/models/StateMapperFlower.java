// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.models;

import net.minecraft.block.properties.IProperty;
import binnie.botany.blocks.BlockFlower;
import binnie.botany.api.genetics.IFlowerType;
import java.util.Map;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

@SideOnly(Side.CLIENT)
public class StateMapperFlower extends StateMapperBase
{
    protected ModelResourceLocation func_178132_a(final IBlockState state) {
        final Map<IProperty<?>, Comparable<?>> properties = Maps.newLinkedHashMap((Map)state.func_177228_b());
        final IFlowerType flowerType = (IFlowerType)state.func_177229_b((IProperty)BlockFlower.FLOWER);
        if (flowerType.getSections() < 2) {
            properties.remove(BlockFlower.SECTION);
        }
        else if (flowerType.getSections() <= (int)state.func_177229_b((IProperty)BlockFlower.SECTION)) {
            properties.put((IProperty<?>)BlockFlower.SECTION, flowerType.getSections() - 1);
        }
        if (state.func_177229_b((IProperty)BlockFlower.SEED)) {
            properties.remove(BlockFlower.SECTION);
            properties.remove(BlockFlower.FLOWER);
            properties.remove(BlockFlower.FLOWERED);
        }
        else {
            properties.remove(BlockFlower.SEED);
        }
        return new ModelResourceLocation("botany:flower", this.func_178131_a((Map)properties));
    }
}
