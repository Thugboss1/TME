// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockLever;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.energycontrol.api.PanelSetting;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockButton;
import net.minecraft.init.Blocks;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;
import net.minecraft.block.properties.PropertyBool;
import com.zuxelus.energycontrol.api.ITouchAction;

public class ItemCardToggle extends ItemCardBase implements ITouchAction
{
    private static final PropertyBool POWERED;
    
    public ItemCardToggle() {
        super(13, "card_toggle");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final IBlockState state = world.func_180495_p(target);
        final Block block = state.func_177230_c();
        if (block == Blocks.field_150442_at || block instanceof BlockButton) {
            reader.setBoolean("value", (Boolean)state.func_177229_b((IProperty)ItemCardToggle.POWERED));
            return CardState.OK;
        }
        return CardState.NO_TARGET;
    }
    
    @Override
    public List<PanelString> getStringData(final int displaySettings, final ICardReader reader, final boolean isServer, final boolean showLabels) {
        final List<PanelString> result = reader.getTitleList();
        final PanelString line = new PanelString();
        if (reader.getBoolean("value")) {
            line.textCenter = "o";
            line.colorCenter = 65280;
        }
        else {
            line.textCenter = "o";
            line.colorCenter = 16711680;
        }
        result.add(line);
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        return null;
    }
    
    @Override
    public boolean enableTouch(final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean runTouchAction(final World world, final ICardReader reader, final ItemStack stack) {
        final BlockPos pos = reader.getTarget();
        if (pos == null) {
            return false;
        }
        IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (block == Blocks.field_150442_at) {
            state = state.func_177231_a((IProperty)ItemCardToggle.POWERED);
            world.func_180501_a(pos, state, 3);
            world.func_175685_c(pos, state.func_177230_c(), false);
            final EnumFacing enumfacing = ((BlockLever.EnumOrientation)state.func_177229_b((IProperty)BlockLever.field_176360_a)).func_176852_c();
            world.func_175685_c(pos.func_177972_a(enumfacing.func_176734_d()), state.func_177230_c(), false);
        }
        if (block instanceof BlockButton) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)ItemCardToggle.POWERED, (Comparable)Boolean.TRUE), 3);
            world.func_175704_b(pos, pos);
            world.func_175685_c(pos, block, false);
            world.func_175685_c(pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)BlockButton.field_176387_N)).func_176734_d()), block, false);
            world.func_175684_a(pos, block, block.func_149738_a(world));
        }
        return false;
    }
    
    @Override
    public void renderImage(final TextureManager manager, final ICardReader reader) {
    }
    
    static {
        POWERED = PropertyBool.func_177716_a("powered");
    }
}
