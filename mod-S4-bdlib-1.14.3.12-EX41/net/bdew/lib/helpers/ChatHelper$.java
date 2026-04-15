// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.helpers;

import scala.reflect.ClassTag$;
import net.minecraft.util.text.TextComponentTranslation;
import scala.collection.Seq;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;

public final class ChatHelper$
{
    public static final ChatHelper$ MODULE$;
    
    static {
        new ChatHelper$();
    }
    
    public TextComponentString str2chat(final String s) {
        return new TextComponentString(s);
    }
    
    public RichChatComponent str2rich(final String s) {
        return new RichChatComponent((ITextComponent)new TextComponentString(s));
    }
    
    public RichChatComponent pimpITextComponent(final ITextComponent v) {
        return new RichChatComponent(v);
    }
    
    public TextComponentString C(final String s) {
        return new TextComponentString(s);
    }
    
    public TextComponentTranslation L(final String s, final Seq<ITextComponent> params) {
        return new TextComponentTranslation(s, (Object[])params.toArray(ClassTag$.MODULE$.apply((Class)ITextComponent.class)));
    }
    
    private ChatHelper$() {
        MODULE$ = this;
    }
}
