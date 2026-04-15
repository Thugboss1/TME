// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.item.Item;
import vazkii.botania.api.item.ICosmeticAttachable;
import baubles.api.BaublesApi;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.block.BlockRedstoneComparator;
import net.minecraft.block.BlockRedstoneRepeater;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.botania.api.item.IBaubleRender;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.ICosmeticBauble;
import vazkii.botania.api.item.IBurstViewerBauble;

public class ItemMonocle extends ItemBauble implements IBurstViewerBauble, ICosmeticBauble
{
    public ItemMonocle() {
        super("monocle");
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.CHARM;
    }
    
    @SideOnly(Side.CLIENT)
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IBaubleRender.RenderType type, final float partialTicks) {
        if (type == IBaubleRender.RenderType.HEAD) {
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.HEAD).func_190926_b();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            IBaubleRender.Helper.translateToHeadLevel(player);
            IBaubleRender.Helper.translateToFace();
            IBaubleRender.Helper.defaultTransforms();
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179109_b(0.5f, -0.2f, armor ? 0.12f : 0.0f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.NONE);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHUD(final ScaledResolution resolution, final EntityPlayer player) {
        final Minecraft mc = Minecraft.func_71410_x();
        final RayTraceResult pos = mc.field_71476_x;
        if (pos == null || pos.func_178782_a() == null) {
            return;
        }
        final IBlockState state = player.field_70170_p.func_180495_p(pos.func_178782_a());
        final Block block = state.func_177230_c();
        player.field_70170_p.func_175625_s(pos.func_178782_a());
        ItemStack dispStack = ItemStack.field_190927_a;
        String text = "";
        if (block == Blocks.field_150488_af) {
            dispStack = new ItemStack(Items.field_151137_ax);
            text = TextFormatting.RED + "" + state.func_177229_b((IProperty)BlockRedstoneWire.field_176351_O);
        }
        else if (block == Blocks.field_150413_aR || block == Blocks.field_150416_aS) {
            dispStack = new ItemStack(Items.field_151107_aW);
            text = "" + state.func_177229_b((IProperty)BlockRedstoneRepeater.field_176410_b);
        }
        else if (block == Blocks.field_150441_bU || block == Blocks.field_150455_bV) {
            dispStack = new ItemStack(Items.field_151132_bS);
            text = ((state.func_177229_b((IProperty)BlockRedstoneComparator.field_176463_b) == BlockRedstoneComparator.Mode.SUBTRACT) ? "-" : "+");
        }
        if (dispStack.func_190926_b()) {
            return;
        }
        final int x = resolution.func_78326_a() / 2 + 15;
        final int y = resolution.func_78328_b() / 2 - 8;
        RenderHelper.func_74520_c();
        mc.func_175599_af().func_180450_b(dispStack, x, y);
        RenderHelper.func_74518_a();
        mc.field_71466_p.func_175063_a(text, (float)(x + 20), (float)(y + 4), 16777215);
    }
    
    public static boolean hasMonocle(final EntityPlayer player) {
        for (int i = 0; i < 7; ++i) {
            final ItemStack stack = BaublesApi.getBaublesHandler(player).getStackInSlot(i);
            if (!stack.func_190926_b()) {
                final Item item = stack.func_77973_b();
                if (item instanceof IBurstViewerBauble) {
                    return true;
                }
                if (item instanceof ICosmeticAttachable) {
                    final ICosmeticAttachable attach = (ICosmeticAttachable)item;
                    final ItemStack cosmetic = attach.getCosmeticItem(stack);
                    if (cosmetic != null && cosmetic.func_77973_b() instanceof IBurstViewerBauble) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
