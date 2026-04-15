// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.text_components;

import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.util.ServerUtils;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.util.StringJoiner;
import net.minecraft.util.text.TextFormatting;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.math.Ticks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentString;

public class Notification extends TextComponentString
{
    public static final ResourceLocation VANILLA_STATUS;
    private final ResourceLocation id;
    private Ticks timer;
    private boolean important;
    
    public static Notification of(final ResourceLocation id, final String text, final ITextComponent... lines) {
        final Notification n = new Notification(id, text);
        for (final ITextComponent line : lines) {
            n.addLine(line);
        }
        return n;
    }
    
    public static Notification of(final ResourceLocation id, final ITextComponent... lines) {
        return of(id, "", lines);
    }
    
    private Notification(final ResourceLocation i, final String text) {
        super(text);
        this.id = i;
        this.timer = Ticks.SECOND.x(3L);
        this.important = false;
    }
    
    public Notification(final Notification n) {
        this(n.getId(), n.func_150261_e());
        this.func_150255_a(n.func_150256_b().func_150232_l());
        for (final ITextComponent line : n.func_150253_a()) {
            this.func_150253_a().add(line.func_150259_f());
        }
        this.setTimer(n.getTimer());
        this.setImportant(n.isImportant());
    }
    
    public Notification addLine(final ITextComponent line) {
        if (!this.func_150253_a().isEmpty()) {
            this.appendText("\n");
        }
        this.appendSibling(line);
        return this;
    }
    
    public Notification setError() {
        this.func_150256_b().func_150238_a(TextFormatting.DARK_RED);
        this.important = true;
        return this;
    }
    
    public Notification appendText(final String text) {
        return this.appendSibling((ITextComponent)new TextComponentString(text));
    }
    
    public Notification appendSibling(final ITextComponent component) {
        super.func_150257_a(component);
        return this;
    }
    
    public int hashCode() {
        return this.id.hashCode();
    }
    
    public boolean equals(final Object o) {
        return o == this || (o instanceof Notification && ((Notification)o).getId().equals((Object)this.getId()));
    }
    
    public String toString() {
        return "Notification{" + StringJoiner.with(", ").joinObjects("id=" + this.id, "siblings=" + this.field_150264_a, "style=" + this.func_150256_b(), "timer=" + this.timer, "important=" + this.important) + '}';
    }
    
    public ResourceLocation getId() {
        return this.id;
    }
    
    public Ticks getTimer() {
        return this.timer;
    }
    
    public Notification setTimer(final Ticks t) {
        this.timer = t;
        return this;
    }
    
    public boolean isImportant() {
        return this.important;
    }
    
    public Notification setImportant(final boolean v) {
        this.important = v;
        return this;
    }
    
    public Notification createCopy() {
        return new Notification(this);
    }
    
    public void send(final MinecraftServer server, @Nullable final EntityPlayer player) {
        ServerUtils.notify(server, player, (ITextComponent)this);
    }
    
    public void send(final MinecraftServer server, @Nullable final ICommandSender sender) {
        if (sender == null) {
            ServerUtils.notify(server, null, (ITextComponent)this);
        }
        else if (sender instanceof EntityPlayer) {
            ServerUtils.notify(server, (EntityPlayer)sender, (ITextComponent)this);
        }
        else {
            sender.func_145747_a((ITextComponent)this);
        }
    }
    
    static {
        VANILLA_STATUS = new ResourceLocation("minecraft", "status");
    }
}
