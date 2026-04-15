// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import net.minecraft.client.particle.Particle;
import com.rwtema.extrautils2.crafting.jei.ParticlePing;
import com.rwtema.extrautils2.RunnableClient;
import com.rwtema.extrautils2.network.XUPacketServerToClient;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.item.Item;
import net.minecraft.world.World;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import java.util.Map;
import java.util.TreeSet;
import java.util.Comparator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import java.util.WeakHashMap;
import com.rwtema.extrautils2.network.XUPacketClientToServer;
import net.minecraft.inventory.Slot;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.GuiScreenEvent;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.settings.KeyBinding;

public class Radar
{
    @SideOnly(Side.CLIENT)
    public static KeyBinding searchForItems;
    static ItemStack lastRenderedStack;
    
    @SideOnly(Side.CLIENT)
    public static void init() {
        ClientRegistry.registerKeyBinding(Radar.searchForItems = new KeyBinding("key.xu2.searchforitems", (IKeyConflictContext)KeyConflictContext.GUI, KeyModifier.NONE, 20, "Extra Utilities 2"));
        Lang.translate(Radar.searchForItems.func_151464_g(), "Search Nearby Inventories for Item");
        MinecraftForge.EVENT_BUS.register((Object)new Radar());
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onTooltip(final RenderTooltipEvent.Pre event) {
        Radar.lastRenderedStack = event.getStack();
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onRenderFinish(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            Radar.lastRenderedStack = StackHelper.empty();
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onKeyPress(final GuiScreenEvent.KeyboardInputEvent.Pre event) {
        if (Minecraft.func_71410_x().field_71462_r != null && Keyboard.getEventKeyState() && Radar.searchForItems.isActiveAndMatches(Keyboard.getEventKey())) {
            final ItemStack stackUnderMouse = this.getStackUnderMouse();
            if (StackHelper.isNonNull(stackUnderMouse)) {
                NetworkHandler.sendPacketToServer(new PacketPing(stackUnderMouse));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    private ItemStack getStackUnderMouse() {
        final GuiScreen guiScreen = Minecraft.func_71410_x().field_71462_r;
        if (guiScreen instanceof GuiContainer) {
            final GuiContainer guiContainer = (GuiContainer)guiScreen;
            final Slot slotUnderMouse = guiContainer.getSlotUnderMouse();
            if (slotUnderMouse != null) {
                final ItemStack stack = slotUnderMouse.func_75211_c();
                if (StackHelper.isNonNull(stack)) {
                    return stack;
                }
            }
        }
        return Radar.lastRenderedStack;
    }
    
    static {
        Radar.lastRenderedStack = StackHelper.empty();
    }
    
    @NetworkHandler.XUPacket
    public static class PacketPing extends XUPacketClientToServer
    {
        static final long TIMEOUT = 10L;
        static final int RANGE = 16;
        static WeakHashMap<EntityPlayer, Long> timeOutsHandler;
        ItemStack stack;
        private EntityPlayer player;
        
        public PacketPing() {
        }
        
        public PacketPing(@Nonnull final ItemStack stack) {
            (this.stack = stack.func_77946_l()).func_77982_d((NBTTagCompound)null);
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeItemStack(this.stack);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.player = player;
            this.stack = this.readItemStack();
        }
        
        @Override
        public Runnable doStuffServer() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokedynamic   BootstrapMethod #0, run:(Lcom/rwtema/extrautils2/crafting/Radar$PacketPing;)Ljava/lang/Runnable;
            //     6: areturn        
            // 
            // The error that occurred was:
            // 
            // java.lang.IllegalStateException: Could not infer any expression.
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
            //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
            //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
            //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        public int getRange(final int x, final int y, final int z, final BlockPos pos) {
            return Math.abs(pos.func_177958_n() - x) + Math.abs(pos.func_177956_o() - y) + Math.abs(pos.func_177952_p() - z);
        }
        
        public boolean inRange(final int x, final int y, final int z, final BlockPos pos) {
            return Math.abs(pos.func_177958_n() - x) <= 16 && Math.abs(pos.func_177956_o() - y) <= 16 && Math.abs(pos.func_177952_p() - z) <= 16;
        }
        
        static {
            PacketPing.timeOutsHandler = new WeakHashMap<EntityPlayer, Long>();
        }
    }
    
    @NetworkHandler.XUPacket
    public static class PacketPong extends XUPacketServerToClient
    {
        public static final int MAX_SIZE = 30;
        ArrayList<BlockPos> positions;
        
        public PacketPong() {
        }
        
        public PacketPong(final ArrayList<BlockPos> positions) {
            this.positions = positions;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeInt(this.positions.size());
            for (final BlockPos position : this.positions) {
                this.writeBlockPos(position);
            }
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            final int size = this.readInt();
            this.positions = new ArrayList<BlockPos>(size);
            for (int i = 0; i < size; ++i) {
                this.positions.add(this.readBlockPos());
            }
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public Runnable doStuffClient() {
            return new RunnableClient() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                    Minecraft.func_71410_x().field_71439_g.func_71053_j();
                    for (final BlockPos position : PacketPong.this.positions) {
                        for (int i = 0; i < 20; ++i) {
                            Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new ParticlePing(Minecraft.func_71410_x().field_71441_e, position));
                        }
                    }
                }
            };
        }
    }
}
