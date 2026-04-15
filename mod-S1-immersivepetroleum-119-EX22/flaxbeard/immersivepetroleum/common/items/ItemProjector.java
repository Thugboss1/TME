// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.items;

import blusunrize.immersiveengineering.common.blocks.TileEntityIESlab;
import net.minecraft.init.Blocks;
import flaxbeard.immersivepetroleum.common.blocks.metal.BlockTypes_Dummy;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice1;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConveyorBelt;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFluidPump;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice0;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import flaxbeard.immersivepetroleum.api.event.SchematicRenderBlockEvent;
import flaxbeard.immersivepetroleum.api.event.SchematicTestEvent;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemBlock;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.Tuple;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import flaxbeard.immersivepetroleum.client.ShaderUtil;
import flaxbeard.immersivepetroleum.api.crafting.LubricatedHandler;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import flaxbeard.immersivepetroleum.common.IPContent;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.util.ActionResult;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import flaxbeard.immersivepetroleum.common.network.RotateSchematicPacket;
import flaxbeard.immersivepetroleum.common.network.IPPacketHandler;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.state.IBlockState;
import flaxbeard.immersivepetroleum.api.event.SchematicPlaceBlockPostEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import flaxbeard.immersivepetroleum.api.event.SchematicPlaceBlockEvent;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockExcavatorDemo;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import net.minecraft.client.Minecraft;
import com.mojang.realmsclient.gui.ChatFormatting;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;

public class ItemProjector extends ItemIPBase
{
    boolean lastDown;
    private int tempCode;
    
    public ItemProjector(final String name) {
        super(name, 1, new String[0]);
        this.lastDown = false;
        this.tempCode = 99999;
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (ItemNBTHelper.hasKey(stack, "multiblock")) {
            String multiblock = ItemNBTHelper.getString(stack, "multiblock");
            final MultiblockHandler.IMultiblock mb = getMultiblock(multiblock);
            if (mb != null) {
                if ("IE:ExcavatorDemo".equals(multiblock)) {
                    multiblock = "IE:Excavator";
                }
                tooltip.add(I18n.func_135052_a("chat.immersivepetroleum.info.schematic.build0", new Object[0]));
                tooltip.add(I18n.func_135052_a("chat.immersivepetroleum.info.schematic.build1", new Object[] { I18n.func_135052_a("desc.immersiveengineering.info.multiblock." + multiblock, new Object[0]) }));
                final int h = mb.getStructureManual().length;
                final int l = mb.getStructureManual()[0].length;
                final int w = mb.getStructureManual()[0][0].length;
                tooltip.add(new StringBuilder().append(ChatFormatting.DARK_GRAY).append(l).append(" x ").append(h).append(" x ").append(w).toString());
                if (ItemNBTHelper.hasKey(stack, "pos")) {
                    final NBTTagCompound pos = ItemNBTHelper.getTagCompound(stack, "pos");
                    final int x = pos.func_74762_e("x");
                    final int y = pos.func_74762_e("y");
                    final int z = pos.func_74762_e("z");
                    tooltip.add(ChatFormatting.DARK_GRAY + I18n.func_135052_a("chat.immersivepetroleum.info.schematic.center", new Object[] { x, y, z }));
                }
                else {
                    tooltip.add(ChatFormatting.DARK_GRAY + I18n.func_135052_a("chat.immersivepetroleum.info.schematic.controls", new Object[] { Minecraft.func_71410_x().field_71474_y.field_74322_I.getDisplayName(), Minecraft.func_71410_x().field_71474_y.field_74311_E.getDisplayName(), Minecraft.func_71410_x().field_71474_y.field_74322_I.getDisplayName() }));
                }
                return;
            }
        }
        tooltip.add(ChatFormatting.DARK_GRAY + I18n.func_135052_a("chat.immersivepetroleum.info.schematic.noMultiblock", new Object[0]));
    }
    
    public static MultiblockHandler.IMultiblock getMultiblock(final String identifier) {
        final List<MultiblockHandler.IMultiblock> multiblocks = MultiblockHandler.getMultiblocks();
        for (final MultiblockHandler.IMultiblock multiblock : multiblocks) {
            if (multiblock.getUniqueName().equals(identifier)) {
                return multiblock;
            }
        }
        if ("IE:ExcavatorDemo".equals(identifier)) {
            return (MultiblockHandler.IMultiblock)MultiblockExcavatorDemo.instance;
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public String func_77653_i(final ItemStack stack) {
        if (stack.func_77942_o()) {
            final NBTTagCompound comp = stack.func_77978_p();
            if (ItemNBTHelper.hasKey(stack, "multiblock")) {
                String multiblock = ItemNBTHelper.getString(stack, "multiblock");
                final MultiblockHandler.IMultiblock mb = getMultiblock(multiblock);
                if (mb != null) {
                    if ("IE:ExcavatorDemo".equals(multiblock)) {
                        multiblock = "IE:Excavator";
                    }
                    return I18n.func_135052_a(this.func_77657_g(stack) + ".name", new Object[] { I18n.func_135052_a("desc.immersiveengineering.info.multiblock." + multiblock, new Object[0]) }).trim();
                }
            }
        }
        return ("" + I18n.func_135052_a(this.func_77657_g(stack) + ".name", new Object[] { "" })).trim();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            list.add((Object)new ItemStack((Item)this, 1, 0));
            final List<MultiblockHandler.IMultiblock> multiblocks = MultiblockHandler.getMultiblocks();
            for (final MultiblockHandler.IMultiblock multiblock : multiblocks) {
                final String str = multiblock.getUniqueName();
                if (!str.equals("IE:BucketWheel")) {
                    if (str.equals("IE:Excavator")) {
                        continue;
                    }
                    final ItemStack stack = new ItemStack((Item)this, 1, 0);
                    ItemNBTHelper.setString(stack, "multiblock", multiblock.getUniqueName());
                    list.add((Object)stack);
                }
            }
            final ItemStack stack2 = new ItemStack((Item)this, 1, 0);
            ItemNBTHelper.setString(stack2, "multiblock", MultiblockExcavatorDemo.instance.getUniqueName());
            setFlipped(stack2, true);
            list.add((Object)stack2);
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer playerIn, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = playerIn.func_184586_b(hand);
        if (ItemNBTHelper.hasKey(stack, "pos") && playerIn.func_70093_af()) {
            ItemNBTHelper.remove(stack, "pos");
            return EnumActionResult.SUCCESS;
        }
        final MultiblockHandler.IMultiblock mb = getMultiblock(ItemNBTHelper.getString(stack, "multiblock"));
        if (ItemNBTHelper.hasKey(stack, "pos") || mb == null) {
            return EnumActionResult.PASS;
        }
        final NBTTagCompound posTag = new NBTTagCompound();
        final IBlockState state = world.func_180495_p(pos);
        BlockPos hit = pos;
        if (!state.func_177230_c().func_176200_f((IBlockAccess)world, pos) && facing == EnumFacing.UP) {
            hit = hit.func_177982_a(0, 1, 0);
        }
        final int mh = mb.getStructureManual().length;
        final int ml = mb.getStructureManual()[0].length;
        final int mw = mb.getStructureManual()[0][0].length;
        final int rotate = getRotation(stack);
        final int xd = (rotate % 2 == 0) ? ml : mw;
        final int zd = (rotate % 2 == 0) ? mw : ml;
        final Vec3d vec = playerIn.func_70040_Z();
        final EnumFacing look = (Math.abs(vec.field_72449_c) > Math.abs(vec.field_72450_a)) ? ((vec.field_72449_c > 0.0) ? EnumFacing.SOUTH : EnumFacing.NORTH) : ((vec.field_72450_a > 0.0) ? EnumFacing.EAST : EnumFacing.WEST);
        if (look == EnumFacing.NORTH || look == EnumFacing.SOUTH) {
            hit = hit.func_177982_a(-xd / 2, 0, 0);
        }
        else if (look == EnumFacing.EAST || look == EnumFacing.WEST) {
            hit = hit.func_177982_a(0, 0, -zd / 2);
        }
        if (look == EnumFacing.NORTH) {
            hit = hit.func_177982_a(0, 0, -zd + 1);
        }
        else if (look == EnumFacing.WEST) {
            hit = hit.func_177982_a(-xd + 1, 0, 0);
        }
        if (playerIn.func_70093_af() && playerIn.func_184812_l_()) {
            if (mb.getUniqueName().equals("IE:ExcavatorDemo")) {
                hit = hit.func_177982_a(0, -2, 0);
            }
            final boolean flip = getFlipped(stack);
            final int idx = 0;
            for (int h = 0; h < mh; ++h) {
                for (int l = 0; l < ml; ++l) {
                    for (int w = 0; w < mw; ++w) {
                        if (mb.getStructureManual()[h][l][w] != null && !mb.getStructureManual()[h][l][w].func_190926_b()) {
                            int xo = l;
                            int zo = w;
                            switch (rotate) {
                                case 1: {
                                    zo = l;
                                    xo = mw - w - 1;
                                    break;
                                }
                                case 2: {
                                    xo = ml - l - 1;
                                    zo = mw - w - 1;
                                    break;
                                }
                                case 3: {
                                    zo = ml - l - 1;
                                    xo = w;
                                    break;
                                }
                            }
                            if (rotate % 2 == 1) {
                                xo = (flip ? xo : (mw - xo - 1));
                            }
                            else {
                                zo = (flip ? zo : (mw - zo - 1));
                            }
                            final BlockPos actualPos = hit.func_177982_a(xo, h, zo);
                            final ItemStack toPlace = mb.getStructureManual()[h][l][w];
                            final IBlockState stt = mb.getBlockstateFromStack(idx, toPlace);
                            final SchematicPlaceBlockEvent placeEvent = new SchematicPlaceBlockEvent(mb, idx, stt, world, rotate, l, h, w);
                            if (!MinecraftForge.EVENT_BUS.post((Event)placeEvent)) {
                                world.func_175656_a(actualPos, placeEvent.getBlockState());
                                final SchematicPlaceBlockPostEvent postEvent = new SchematicPlaceBlockPostEvent(mb, idx, stt, actualPos, world, rotate, l, h, w);
                                MinecraftForge.EVENT_BUS.post((Event)postEvent);
                            }
                        }
                    }
                }
            }
            return EnumActionResult.SUCCESS;
        }
        posTag.func_74768_a("x", hit.func_177958_n());
        posTag.func_74768_a("y", hit.func_177956_o());
        posTag.func_74768_a("z", hit.func_177952_p());
        ItemNBTHelper.setTagCompound(stack, "pos", posTag);
        return EnumActionResult.SUCCESS;
    }
    
    public static int getRotation(final ItemStack stack) {
        if (ItemNBTHelper.hasKey(stack, "rotate")) {
            return ItemNBTHelper.getInt(stack, "rotate");
        }
        return 0;
    }
    
    public static boolean getFlipped(final ItemStack stack) {
        return ItemNBTHelper.hasKey(stack, "flip") && ItemNBTHelper.getBoolean(stack, "flip");
    }
    
    public static void rotateClient(final ItemStack stack) {
        final int newRotate = (getRotation(stack) + 1) % 4;
        final boolean flip = getFlipped(stack);
        setRotate(stack, newRotate);
        IPPacketHandler.INSTANCE.sendToServer((IMessage)new RotateSchematicPacket(newRotate, flip));
    }
    
    public static void flipClient(final ItemStack stack) {
        final int newRotate = getRotation(stack);
        final boolean flip = !getFlipped(stack);
        setFlipped(stack, flip);
        IPPacketHandler.INSTANCE.sendToServer((IMessage)new RotateSchematicPacket(newRotate, flip));
    }
    
    public static void setRotate(final ItemStack stack, final int rotate) {
        ItemNBTHelper.setInt(stack, "rotate", rotate);
    }
    
    public static void setFlipped(final ItemStack stack, final boolean flip) {
        ItemNBTHelper.setBoolean(stack, "flip", flip);
    }
    
    public ActionResult<ItemStack> onItemRightClick(final ItemStack stack, final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        if (ItemNBTHelper.hasKey(stack, "pos") && playerIn.func_70093_af()) {
            ItemNBTHelper.remove(stack, "pos");
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void handleKeypress(final TickEvent.ClientTickEvent event) {
        final Minecraft mc = ClientUtils.mc();
        if (event.phase == TickEvent.Phase.START && mc.field_71439_g != null) {
            final ItemStack mainItem = mc.field_71439_g.func_184614_ca();
            final ItemStack secondItem = mc.field_71439_g.func_184592_cb();
            final boolean main = !mainItem.func_190926_b() && mainItem.func_77973_b() == IPContent.itemProjector && ItemNBTHelper.hasKey(mainItem, "multiblock");
            final boolean off = !secondItem.func_190926_b() && secondItem.func_77973_b() == IPContent.itemProjector && ItemNBTHelper.hasKey(secondItem, "multiblock");
            final ItemStack target = main ? mainItem : secondItem;
            final World world = (World)mc.field_71441_e;
            if (main || off) {
                int code = mc.field_71474_y.field_74322_I.func_151463_i();
                if (code != 99999 && !ItemNBTHelper.hasKey(target, "pos")) {
                    if (code < 0) {
                        code += 100;
                        if (Mouse.isButtonDown(code)) {
                            if (!this.lastDown) {
                                if (mc.field_71439_g.func_70093_af()) {
                                    flipClient(target);
                                }
                                else {
                                    rotateClient(target);
                                }
                            }
                            this.tempCode = code - 100;
                            mc.field_71474_y.field_74322_I.func_151462_b(99999);
                        }
                    }
                    else if (Keyboard.isKeyDown(code)) {
                        if (!this.lastDown) {
                            if (mc.field_71439_g.func_70093_af()) {
                                flipClient(target);
                            }
                            else {
                                rotateClient(target);
                            }
                        }
                        this.tempCode = code;
                        mc.field_71474_y.field_74322_I.func_151462_b(99999);
                    }
                }
            }
        }
        else if (event.phase == TickEvent.Phase.END && this.tempCode != 99999) {
            mc.field_71474_y.field_74322_I.func_151462_b(this.tempCode);
            this.tempCode = 99999;
            this.lastDown = true;
        }
        else if (this.tempCode == 99999) {
            this.lastDown = false;
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void renderLast(final RenderWorldLastEvent event) {
        final Minecraft mc = ClientUtils.mc();
        GlStateManager.func_179094_E();
        if (mc.field_71439_g != null) {
            final ItemStack mainItem = mc.field_71439_g.func_184614_ca();
            final ItemStack secondItem = mc.field_71439_g.func_184592_cb();
            final boolean main = !mainItem.func_190926_b() && mainItem.func_77973_b() == IPContent.itemProjector && ItemNBTHelper.hasKey(mainItem, "multiblock");
            final boolean off = !secondItem.func_190926_b() && secondItem.func_77973_b() == IPContent.itemProjector && ItemNBTHelper.hasKey(secondItem, "multiblock");
            for (int i = 0; i < 11; ++i) {
                GlStateManager.func_179094_E();
                final ItemStack stack = (i == 10) ? secondItem : mc.field_71439_g.field_71071_by.func_70301_a(i);
                if (!stack.func_190926_b() && stack.func_77973_b() == IPContent.itemProjector && ItemNBTHelper.hasKey(stack, "multiblock")) {
                    this.renderSchematic(stack, (EntityPlayer)mc.field_71439_g, mc.field_71439_g.field_70170_p, event.getPartialTicks(), i == mc.field_71439_g.field_71071_by.field_70461_c || (i == 10 && off));
                }
                GlStateManager.func_179121_F();
            }
        }
        if (mc.field_71439_g != null) {
            final ItemStack mainItem = mc.field_71439_g.func_184614_ca();
            final ItemStack secondItem = mc.field_71439_g.func_184592_cb();
            final boolean main = mainItem != null && mainItem.func_77973_b() == Item.func_150898_a((Block)IPContent.blockMetalDevice);
            final boolean off = secondItem != null && secondItem.func_77973_b() == Item.func_150898_a((Block)IPContent.blockMetalDevice);
            if (main || off) {
                final BlockPos base = mc.field_71439_g.func_180425_c();
                for (int x = -16; x <= 16; ++x) {
                    for (int z = -16; z <= 16; ++z) {
                        for (int y = -16; y <= 16; ++y) {
                            final BlockPos pos = base.func_177982_a(x, y, z);
                            final TileEntity te = mc.field_71439_g.field_70170_p.func_175625_s(pos);
                            if (te != null) {
                                final LubricatedHandler.ILubricationHandler handler = LubricatedHandler.getHandlerForTile(te);
                                if (handler != null) {
                                    final Tuple<BlockPos, EnumFacing> target = handler.getGhostBlockPosition(mc.field_71439_g.field_70170_p, te);
                                    if (target != null) {
                                        final BlockPos targetPos = (BlockPos)target.func_76341_a();
                                        final EnumFacing targetFacing = (EnumFacing)target.func_76340_b();
                                        if (mc.field_71439_g.field_70170_p.func_180495_p(targetPos).func_177230_c().func_176200_f((IBlockAccess)mc.field_71439_g.field_70170_p, targetPos) && mc.field_71439_g.field_70170_p.func_180495_p(targetPos.func_177984_a()).func_177230_c().func_176200_f((IBlockAccess)mc.field_71439_g.field_70170_p, targetPos.func_177984_a())) {
                                            GlStateManager.func_179094_E();
                                            final float alpha = 0.5f;
                                            ShaderUtil.alpha_static(alpha, (float)mc.field_71439_g.field_70173_aa);
                                            final double px = TileEntityRendererDispatcher.field_147554_b;
                                            final double py = TileEntityRendererDispatcher.field_147555_c;
                                            final double pz = TileEntityRendererDispatcher.field_147552_d;
                                            GlStateManager.func_179137_b(targetPos.func_177958_n() - px, targetPos.func_177956_o() - py, targetPos.func_177952_p() - pz);
                                            GlStateManager.func_179137_b(0.5, -0.13, 0.5);
                                            switch (targetFacing) {
                                                case SOUTH: {
                                                    GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
                                                    break;
                                                }
                                                case NORTH: {
                                                    GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                                                    break;
                                                }
                                                case WEST: {
                                                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                                                }
                                            }
                                            GlStateManager.func_179137_b(0.02, 0.0, 0.019);
                                            GlStateManager.func_179152_a(1.5384616f, 1.5384616f, 1.5384616f);
                                            GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
                                            final ItemStack toRender = new ItemStack(Item.func_150898_a((Block)IPContent.blockMetalDevice));
                                            ClientUtils.mc().func_175599_af().func_181564_a(toRender, ItemCameraTransforms.TransformType.FIXED);
                                            ShaderUtil.releaseShader();
                                            GlStateManager.func_179121_F();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        GlStateManager.func_179121_F();
    }
    
    public void renderSchematic(final ItemStack target, final EntityPlayer player, final World world, final float partialTicks, final boolean shouldRenderMoving) {
        final Minecraft mc = ClientUtils.mc();
        final MultiblockHandler.IMultiblock mb = getMultiblock(ItemNBTHelper.getString(target, "multiblock"));
        if (mb != null) {
            final ItemStack heldStack = player.func_184614_ca();
            final int mh = mb.getStructureManual().length;
            final int ml = mb.getStructureManual()[0].length;
            final int mw = mb.getStructureManual()[0][0].length;
            final int rotate = getRotation(target);
            final boolean flip = getFlipped(target);
            final int xd = (rotate % 2 == 0) ? ml : mw;
            final int zd = (rotate % 2 == 0) ? mw : ml;
            BlockPos hit = null;
            boolean isPlaced = false;
            if (ItemNBTHelper.hasKey(target, "pos")) {
                final NBTTagCompound pos = ItemNBTHelper.getTagCompound(target, "pos");
                final int x = pos.func_74762_e("x");
                final int y = pos.func_74762_e("y");
                final int z = pos.func_74762_e("z");
                hit = new BlockPos(x, y, z);
                isPlaced = true;
            }
            else if (shouldRenderMoving && ClientUtils.mc().field_71476_x != null && ClientUtils.mc().field_71476_x.field_72313_a == RayTraceResult.Type.BLOCK) {
                final BlockPos pos2 = ClientUtils.mc().field_71476_x.func_178782_a();
                final IBlockState state = world.func_180495_p(pos2);
                if (state.func_177230_c().func_176200_f((IBlockAccess)world, pos2) || ClientUtils.mc().field_71476_x.field_178784_b != EnumFacing.UP) {
                    hit = pos2;
                }
                else {
                    hit = pos2.func_177982_a(0, 1, 0);
                }
                final Vec3d vec = mc.field_71439_g.func_70040_Z();
                final EnumFacing facing = (Math.abs(vec.field_72449_c) > Math.abs(vec.field_72450_a)) ? ((vec.field_72449_c > 0.0) ? EnumFacing.SOUTH : EnumFacing.NORTH) : ((vec.field_72450_a > 0.0) ? EnumFacing.EAST : EnumFacing.WEST);
                if (facing == EnumFacing.NORTH || facing == EnumFacing.SOUTH) {
                    hit = hit.func_177982_a(-xd / 2, 0, 0);
                }
                else if (facing == EnumFacing.EAST || facing == EnumFacing.WEST) {
                    hit = hit.func_177982_a(0, 0, -zd / 2);
                }
                if (facing == EnumFacing.NORTH) {
                    hit = hit.func_177982_a(0, 0, -zd + 1);
                }
                else if (facing == EnumFacing.WEST) {
                    hit = hit.func_177982_a(-xd + 1, 0, 0);
                }
            }
            if (hit != null) {
                if (mb.getUniqueName().equals("IE:ExcavatorDemo")) {
                    hit = hit.func_177982_a(0, -2, 0);
                }
                final double px = TileEntityRendererDispatcher.field_147554_b;
                final double py = TileEntityRendererDispatcher.field_147555_c;
                final double pz = TileEntityRendererDispatcher.field_147552_d;
                final BlockRendererDispatcher blockRender = Minecraft.func_71410_x().func_175602_ab();
                GlStateManager.func_179137_b(hit.func_177958_n() - px, hit.func_177956_o() - py, hit.func_177952_p() - pz);
                GlStateManager.func_179140_f();
                if (Minecraft.func_71379_u()) {
                    GlStateManager.func_179103_j(7425);
                }
                else {
                    GlStateManager.func_179103_j(7424);
                }
                ClientUtils.mc().func_110434_K().func_110577_a(TextureMap.field_110575_b);
                final Tessellator tessellator = Tessellator.func_178181_a();
                final BufferBuilder buffer = tessellator.func_178180_c();
                final float flicker = (world.field_73012_v.nextInt(10) == 0) ? 0.75f : ((world.field_73012_v.nextInt(20) == 0) ? 0.5f : 1.0f);
                boolean perfect = true;
                int idx = 0;
                for (int h = 0; h < mh; ++h) {
                    boolean slicePerfect = true;
                    for (int l = 0; l < ml; ++l) {
                        for (int w = 0; w < mw; ++w) {
                            final BlockPos pos3 = new BlockPos(l, h, w);
                            GlStateManager.func_179094_E();
                            if (mb.getStructureManual()[h][l][w] != null && !mb.getStructureManual()[h][l][w].func_190926_b()) {
                                final BlockPos blockPos = new BlockPos(0, 0, 0);
                                int xo = l;
                                int zo = w;
                                switch (rotate) {
                                    case 1: {
                                        zo = l;
                                        xo = mw - w - 1;
                                        break;
                                    }
                                    case 2: {
                                        xo = ml - l - 1;
                                        zo = mw - w - 1;
                                        break;
                                    }
                                    case 3: {
                                        zo = ml - l - 1;
                                        xo = w;
                                        break;
                                    }
                                }
                                if (rotate % 2 == 1) {
                                    xo = (flip ? xo : (mw - xo - 1));
                                }
                                else {
                                    zo = (flip ? zo : (mw - zo - 1));
                                }
                                final BlockPos actualPos = hit.func_177982_a(xo, h, zo);
                                IBlockState otherState = null;
                                if (!heldStack.func_190926_b() && heldStack.func_77973_b() instanceof ItemBlock) {
                                    otherState = ((ItemBlock)heldStack.func_77973_b()).func_179223_d().func_176203_a(heldStack.func_77952_i());
                                }
                                final ItemStack stack = mb.getStructureManual()[h][l][w];
                                final IBlockState state2 = mb.getBlockstateFromStack(idx, stack);
                                final IBlockState actualState = world.func_180495_p(actualPos);
                                boolean stateEqual = actualState.equals(state2);
                                boolean otherStateEqual = otherState != null && otherState.equals(state2);
                                final int[] oreIDs;
                                final int[] ids = oreIDs = OreDictionary.getOreIDs(stack);
                                for (final int id : oreIDs) {
                                    final String idS = OreDictionary.getOreName(id);
                                    if (Utils.isOreBlockAt(world, actualPos, idS)) {
                                        stateEqual = true;
                                    }
                                }
                                final SchematicTestEvent testEvent = new SchematicTestEvent(stateEqual, mb, idx, stack, world, actualPos, rotate, l, h, w);
                                MinecraftForge.EVENT_BUS.post((Event)testEvent);
                                stateEqual = testEvent.isEqual();
                                if (!heldStack.func_190926_b() && otherState != null) {
                                    final int[] oreIDs2;
                                    final int[] ids2 = oreIDs2 = OreDictionary.getOreIDs(heldStack);
                                    for (final int id2 : oreIDs2) {
                                        for (final int id3 : ids) {
                                            if (id3 == id2) {
                                                otherStateEqual = true;
                                            }
                                        }
                                    }
                                }
                                final boolean isEmpty = world.func_180495_p(actualPos).func_177230_c().func_176200_f((IBlockAccess)world, actualPos);
                                perfect &= stateEqual;
                                if (!stateEqual && isEmpty) {
                                    slicePerfect = false;
                                    final float alpha = otherStateEqual ? 0.75f : 0.5f;
                                    ShaderUtil.alpha_static(flicker * alpha, mc.field_71439_g.field_70173_aa + partialTicks);
                                    GlStateManager.func_179109_b((float)xo, (float)h, (float)zo);
                                    GlStateManager.func_179137_b(0.5, 0.5, 0.5);
                                    GlStateManager.func_179139_a(2.01, 2.01, 2.01);
                                    final SchematicRenderBlockEvent renderEvent = new SchematicRenderBlockEvent(mb, idx, stack, world, rotate, l, h, w);
                                    if (!MinecraftForge.EVENT_BUS.post((Event)renderEvent)) {
                                        final ItemStack toRender = renderEvent.getItemStack();
                                        ClientUtils.mc().func_175599_af().func_181564_a(toRender, ItemCameraTransforms.TransformType.FIXED);
                                    }
                                    ShaderUtil.releaseShader();
                                }
                            }
                            GlStateManager.func_179121_F();
                            ++idx;
                        }
                    }
                    if (!slicePerfect && isPlaced) {
                        break;
                    }
                }
                idx = 0;
                GlStateManager.func_179097_i();
                for (int h = 0; h < mh; ++h) {
                    boolean slicePerfect = true;
                    for (int l = 0; l < ml; ++l) {
                        for (int w = 0; w < mw; ++w) {
                            final BlockPos pos3 = new BlockPos(l, h, w);
                            GlStateManager.func_179094_E();
                            if (mb.getStructureManual()[h][l][w] != null && !mb.getStructureManual()[h][l][w].func_190926_b()) {
                                final BlockPos blockPos = new BlockPos(0, 0, 0);
                                int xo = l;
                                int zo = w;
                                switch (rotate) {
                                    case 1: {
                                        zo = l;
                                        xo = mw - w - 1;
                                        break;
                                    }
                                    case 2: {
                                        xo = ml - l - 1;
                                        zo = mw - w - 1;
                                        break;
                                    }
                                    case 3: {
                                        zo = ml - l - 1;
                                        xo = w;
                                        break;
                                    }
                                }
                                if (rotate % 2 == 1) {
                                    xo = (flip ? xo : (mw - xo - 1));
                                }
                                else {
                                    zo = (flip ? zo : (mw - zo - 1));
                                }
                                final BlockPos actualPos = hit.func_177982_a(xo, h, zo);
                                IBlockState otherState = null;
                                if (!heldStack.func_190926_b() && heldStack.func_77973_b() instanceof ItemBlock) {
                                    otherState = ((ItemBlock)heldStack.func_77973_b()).func_179223_d().func_176203_a(heldStack.func_77952_i());
                                }
                                final ItemStack stack = mb.getStructureManual()[h][l][w];
                                final IBlockState state2 = mb.getBlockstateFromStack(idx, stack);
                                final IBlockState actualState = world.func_180495_p(actualPos);
                                boolean stateEqual = actualState.equals(state2);
                                boolean otherStateEqual = otherState != null && otherState.equals(state2);
                                final int[] oreIDs3;
                                final int[] ids = oreIDs3 = OreDictionary.getOreIDs(stack);
                                for (final int id : oreIDs3) {
                                    final String idS = OreDictionary.getOreName(id);
                                    if (Utils.isOreBlockAt(world, actualPos, idS)) {
                                        stateEqual = true;
                                    }
                                }
                                final SchematicTestEvent testEvent = new SchematicTestEvent(stateEqual, mb, idx, stack, world, actualPos, rotate, l, h, w);
                                MinecraftForge.EVENT_BUS.post((Event)testEvent);
                                stateEqual = testEvent.isEqual();
                                if (!heldStack.func_190926_b() && otherState != null) {
                                    final int[] oreIDs4;
                                    final int[] ids2 = oreIDs4 = OreDictionary.getOreIDs(heldStack);
                                    for (final int id2 : oreIDs4) {
                                        for (final int id3 : ids) {
                                            if (id3 == id2) {
                                                otherStateEqual = true;
                                            }
                                        }
                                    }
                                }
                                if (!stateEqual) {
                                    final boolean isEmpty = world.func_180495_p(actualPos).func_177230_c().func_176200_f((IBlockAccess)world, actualPos);
                                    if (isEmpty) {
                                        slicePerfect = false;
                                    }
                                    if (!isEmpty || otherStateEqual) {
                                        GlStateManager.func_179094_E();
                                        GlStateManager.func_179090_x();
                                        GlStateManager.func_179147_l();
                                        GlStateManager.func_179129_p();
                                        GlStateManager.func_179120_a(770, 771, 1, 0);
                                        GlStateManager.func_179103_j(7425);
                                        final float r = 1.0f;
                                        final float g = isEmpty ? 1.0f : 0.0f;
                                        final float b = isEmpty ? 1.0f : 0.0f;
                                        final float alpha2 = 0.375f * flicker;
                                        GlStateManager.func_179137_b(xo + 0.5, h + 0.5, zo + 0.5);
                                        GlStateManager.func_179139_a(1.01, 1.01, 1.01);
                                        GlStateManager.func_187441_d(2.0f);
                                        buffer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
                                        buffer.func_181662_b(-0.5, 0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, 0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, 0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, 0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, 0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, 0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, 0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, 0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, 0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, -0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, 0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, -0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, 0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, -0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, 0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, -0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, -0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, -0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, -0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, -0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(0.5, -0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, -0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, -0.5, 0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        buffer.func_181662_b(-0.5, -0.5, -0.5).func_181666_a(r, g, b, alpha2).func_181675_d();
                                        tessellator.func_78381_a();
                                        buffer.func_178969_c(0.0, 0.0, 0.0);
                                        GlStateManager.func_179103_j(7424);
                                        GlStateManager.func_179089_o();
                                        GlStateManager.func_179084_k();
                                        GlStateManager.func_179098_w();
                                        GlStateManager.func_179121_F();
                                    }
                                }
                            }
                            GlStateManager.func_179121_F();
                            ++idx;
                        }
                    }
                    if (!slicePerfect && isPlaced) {
                        break;
                    }
                }
                if (perfect) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179090_x();
                    GlStateManager.func_179147_l();
                    GlStateManager.func_179129_p();
                    GlStateManager.func_179120_a(770, 771, 1, 0);
                    GlStateManager.func_179103_j(7425);
                    final float r2 = 0.0f;
                    final float g2 = 1.0f;
                    final float b2 = 0.0f;
                    GlStateManager.func_179109_b(0.0f, 0.0f, 0.0f);
                    GlStateManager.func_179152_a((float)xd, (float)mh, (float)zd);
                    GlStateManager.func_187441_d(2.0f);
                    buffer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
                    buffer.func_181662_b(0.0, 1.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 1.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 1.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 1.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 1.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 1.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 1.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 1.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 1.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 0.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 1.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 0.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 1.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 0.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 1.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 0.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 0.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 0.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 0.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 0.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(1.0, 0.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 0.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 0.0, 1.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    buffer.func_181662_b(0.0, 0.0, 0.0).func_181666_a(r2, g2, b2, 0.375f).func_181675_d();
                    tessellator.func_78381_a();
                    buffer.func_178969_c(0.0, 0.0, 0.0);
                    GlStateManager.func_179103_j(7424);
                    GlStateManager.func_179089_o();
                    GlStateManager.func_179084_k();
                    GlStateManager.func_179098_w();
                    GlStateManager.func_179121_F();
                }
                RenderHelper.func_74518_a();
                GlStateManager.func_179101_C();
                GlStateManager.func_179147_l();
                RenderHelper.func_74518_a();
            }
        }
        GlStateManager.func_179126_j();
    }
    
    @SubscribeEvent
    public void handlePumpPlace(final SchematicPlaceBlockPostEvent event) {
        final MultiblockHandler.IMultiblock mb = event.getMultiblock();
        final IBlockState state = event.getBlockState();
        if (event.getH() < mb.getStructureManual().length - 1) {
            final ItemStack stack = mb.getStructureManual()[event.getH() + 1][event.getL()][event.getW()];
            if (stack != null && !stack.func_190926_b() && state.func_177230_c() == IEContent.blockMetalDevice0 && state.func_177230_c().func_176201_c(state) == BlockTypes_MetalDevice0.FLUID_PUMP.getMeta() && stack.func_77952_i() == BlockTypes_MetalDevice0.FLUID_PUMP.getMeta() && stack.func_77973_b() == Item.func_150898_a((Block)IEContent.blockMetalDevice0)) {
                final TileEntityFluidPump pump = (TileEntityFluidPump)event.getWorld().func_175625_s(event.getPos());
                pump.placeDummies(event.getPos(), state, EnumFacing.UP, 0.0f, 0.0f, 0.0f);
                event.getWorld().func_175656_a(event.getPos(), event.getBlockState());
            }
        }
    }
    
    @SubscribeEvent
    public void handleConveyorPlace(final SchematicPlaceBlockPostEvent event) {
        final MultiblockHandler.IMultiblock mb = event.getMultiblock();
        final IBlockState state = event.getBlockState();
        if ((mb.getUniqueName().equals("IE:AutoWorkbench") || mb.getUniqueName().equals("IE:BottlingMachine") || mb.getUniqueName().equals("IE:Assembler") || mb.getUniqueName().equals("IE:BottlingMachine") || mb.getUniqueName().equals("IE:MetalPress")) && state.func_177230_c() == IEContent.blockConveyor) {
            final TileEntity te = event.getWorld().func_175625_s(event.getPos());
            if (te instanceof TileEntityConveyorBelt) {
                final TileEntityConveyorBelt conveyor = (TileEntityConveyorBelt)te;
                final ResourceLocation rl = new ResourceLocation("immersiveengineering", "conveyor");
                final ConveyorHandler.IConveyorBelt subType = ConveyorHandler.getConveyor(rl, (TileEntity)conveyor);
                conveyor.setConveyorSubtype(subType);
                final EnumFacing facing = ((TileEntityConveyorBelt)te).facing;
                if ((mb.getUniqueName().equals("IE:AutoWorkbench") && (event.getW() != 1 || event.getL() != 2)) || mb.getUniqueName().equals("IE:BottlingMachine")) {
                    conveyor.setFacing(event.getRotate().func_176746_e());
                }
                else if (mb.getUniqueName().equals("IE:AutoWorkbench") && (event.getRotate() == EnumFacing.WEST || event.getRotate() == EnumFacing.EAST)) {
                    conveyor.setFacing(event.getRotate().func_176734_d());
                }
                else {
                    conveyor.setFacing(event.getRotate());
                }
                event.getWorld().func_175656_a(event.getPos(), event.getBlockState());
            }
        }
    }
    
    @SubscribeEvent
    public void handleConveyorTest(final SchematicTestEvent event) {
        final MultiblockHandler.IMultiblock mb = event.getMultiblock();
        final IBlockState state = event.getMultiblock().getBlockstateFromStack(event.getIndex(), event.getItemStack());
        if ((mb.getUniqueName().equals("IE:AutoWorkbench") || mb.getUniqueName().equals("IE:BottlingMachine") || mb.getUniqueName().equals("IE:Assembler") || mb.getUniqueName().equals("IE:BottlingMachine") || mb.getUniqueName().equals("IE:MetalPress")) && state.func_177230_c() == IEContent.blockConveyor) {
            final TileEntity te = event.getWorld().func_175625_s(event.getPos());
            if (!(te instanceof TileEntityConveyorBelt)) {
                event.setIsEqual(false);
                return;
            }
            final ConveyorHandler.IConveyorBelt subtype = ((TileEntityConveyorBelt)te).getConveyorSubtype();
            if (subtype != null && subtype.getConveyorDirection() != ConveyorHandler.ConveyorDirection.HORIZONTAL) {
                event.setIsEqual(false);
                return;
            }
            final EnumFacing facing = ((TileEntityConveyorBelt)te).facing;
            if ((event.isEqual() && mb.getUniqueName().equals("IE:AutoWorkbench") && (event.getW() != 1 || event.getL() != 2)) || mb.getUniqueName().equals("IE:BottlingMachine")) {
                if (facing != event.getRotate().func_176746_e()) {
                    event.setIsEqual(false);
                    return;
                }
            }
            else if (facing != event.getRotate()) {
                event.setIsEqual(false);
                return;
            }
        }
        if (mb.getUniqueName().equals("IP:DistillationTower") && state.func_177230_c() == IEContent.blockMetalDecorationSlabs1 && event.getWorld().func_180495_p(event.getPos()).func_177230_c() == IEContent.blockMetalDecorationSlabs1) {
            event.setIsEqual(true);
        }
    }
    
    @SubscribeEvent
    public void handleMultiblockComplete(final MultiblockHandler.MultiblockFormEvent event) {
    }
    
    public boolean doesIntersect(final EntityPlayer player, final ItemStack target, final BlockPos check) {
        final MultiblockHandler.IMultiblock mb = getMultiblock(ItemNBTHelper.getString(target, "multiblock"));
        if (mb != null) {
            final int mh = mb.getStructureManual().length;
            final int ml = mb.getStructureManual()[0].length;
            final int mw = mb.getStructureManual()[0][0].length;
            final int rotate = getRotation(target);
            final boolean flip = getFlipped(target);
            final int xd = (rotate % 2 == 0) ? ml : mw;
            final int zd = (rotate % 2 == 0) ? mw : ml;
            final boolean isPlaced = false;
            if (ItemNBTHelper.hasKey(target, "pos")) {
                final NBTTagCompound pos = ItemNBTHelper.getTagCompound(target, "pos");
                final int x = pos.func_74762_e("x");
                final int y = pos.func_74762_e("y");
                final int z = pos.func_74762_e("z");
                final BlockPos hit = new BlockPos(x, y, z);
                final BlockPos end = hit.func_177982_a(xd, mh, zd);
                return check.func_177958_n() >= hit.func_177958_n() && check.func_177958_n() <= end.func_177958_n() && check.func_177956_o() >= hit.func_177956_o() && check.func_177956_o() <= end.func_177956_o() && check.func_177952_p() >= hit.func_177952_p() && check.func_177952_p() <= end.func_177952_p();
            }
        }
        return false;
    }
    
    @SubscribeEvent
    public void handleConveyorsAndPipes(final SchematicRenderBlockEvent event) {
        if (event.getMultiblock().getUniqueName().equals("IE:BottlingMachine") && event.getH() == 2) {
            event.setCanceled(true);
        }
        final IBlockState state = event.getMultiblock().getBlockstateFromStack(event.getIndex(), event.getItemStack());
        if (state.func_177230_c() == IEContent.blockMetalDevice1 && BlockTypes_MetalDevice1.values()[state.func_177230_c().func_176201_c(state)] == BlockTypes_MetalDevice1.FLUID_PIPE) {
            event.setItemStack(new ItemStack((Block)IPContent.blockDummy, 1, BlockTypes_Dummy.PIPE.getMeta()));
        }
        else if (state.func_177230_c() == IEContent.blockConveyor) {
            event.setItemStack(new ItemStack((Block)IPContent.blockDummy, 1, BlockTypes_Dummy.CONVEYOR.getMeta()));
        }
        final EnumFacing rotate = event.getRotate();
        final MultiblockHandler.IMultiblock mb = event.getMultiblock();
        if (state.func_177230_c() == IEContent.blockConveyor) {
            switch (rotate) {
                case WEST: {
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case NORTH: {
                    GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case SOUTH: {
                    GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
            }
            if ((mb.getUniqueName().equals("IE:AutoWorkbench") && (event.getW() != 1 || event.getL() != 2)) || mb.getUniqueName().equals("IE:BottlingMachine")) {
                GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
            }
            else if (mb.getUniqueName().equals("IE:AutoWorkbench") && (rotate == EnumFacing.WEST || rotate == EnumFacing.EAST)) {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            }
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        }
        else if (state.func_177230_c() == IEContent.blockMetalDevice0 && BlockTypes_MetalDevice0.values()[state.func_177230_c().func_176201_c(state)] == BlockTypes_MetalDevice0.FLUID_PUMP) {
            GlStateManager.func_179109_b(0.0f, 0.225f, 0.0f);
            GlStateManager.func_179152_a(0.9f, 0.9f, 0.9f);
        }
        else if (state.func_177230_c() == Blocks.field_150331_J) {
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        }
        if (mb.getUniqueName().equals("IP:DistillationTower") && state.func_177230_c() == IEContent.blockMetalDecorationSlabs1) {
            GlStateManager.func_179109_b(0.0f, 0.25f, 0.0f);
        }
    }
    
    @SubscribeEvent
    public void handleSlabPlace(final SchematicPlaceBlockPostEvent event) {
        final MultiblockHandler.IMultiblock mb = event.getMultiblock();
        final IBlockState state = event.getBlockState();
        if (mb.getUniqueName().equals("IP:DistillationTower")) {
            final TileEntity te = event.getWorld().func_175625_s(event.getPos());
            if (te instanceof TileEntityIESlab) {
                ((TileEntityIESlab)te).slabType = 1;
            }
        }
    }
}
