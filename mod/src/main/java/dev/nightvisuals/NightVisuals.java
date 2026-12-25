package dev.nightvisuals;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import java.nio.file.*;
import java.util.*;
import java.io.*;
public class NightVisuals implements ClientModInitializer {
 static String[] names={"FPS","Coordinates","Clock","Biome","Direction","Keystrokes","Armor","Ping","Dimension"};
 static boolean[] enabled={true,true,true,true,true,true,true,true,true};
 static int color=0xFFA78BFA;
 static Path config;
 static KeyBinding menu;
 public void onInitializeClient(){
  config=MinecraftClient.getInstance().runDirectory.toPath().resolve("config/nightvisuals.properties"); load();
  menu=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.nightvisuals.menu",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,KeyBinding.Category.MISC));
  ClientTickEvents.END_CLIENT_TICK.register(client->{while(menu.wasPressed())client.setScreen(new Settings());});
 }
 static void load(){try{Properties p=new Properties();try(var in=Files.newInputStream(config)){p.load(in);}for(int i=0;i<names.length;i++)enabled[i]=Boolean.parseBoolean(p.getProperty(names[i],""+enabled[i]));color=(int)Long.parseLong(p.getProperty("color",""+(color&0xffffffffL)));}catch(Exception ignored){}}
 static void save(){try{Files.createDirectories(config.getParent());Properties p=new Properties();for(int i=0;i<names.length;i++)p.setProperty(names[i],""+enabled[i]);p.setProperty("color",""+(color&0xffffffffL));try(var out=Files.newOutputStream(config)){p.store(out,"Night Visuals");}}catch(Exception ignored){}}
 static void draw(DrawContext c){
  MinecraftClient m=MinecraftClient.getInstance();if(m.player==null||m.world==null||m.options.hudHidden)return;
  int x=8,y=8; var t=m.textRenderer;
  c.drawText(t,"NIGHT VISUALS",x,y,color,true);y+=14;
  for(int i=0;i<names.length;i++){if(!enabled[i]||i==5||i==6)continue;String v=switch(i){
   case 0 -> m.getCurrentFps()+" FPS";
   case 1 -> String.format(Locale.ROOT,"XYZ  %.0f / %.0f / %.0f",m.player.getX(),m.player.getY(),m.player.getZ());
   case 2 -> java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"));
   case 3 -> "Biome  "+m.world.getBiome(m.player.getBlockPos()).getKey().map(k->k.getValue().getPath()).orElse("unknown");
   case 4 -> "Facing  "+m.player.getHorizontalFacing().toString().toLowerCase(Locale.ROOT);
   case 7 -> m.getNetworkHandler()==null?"Ping  --":m.getNetworkHandler().getPlayerListEntry(m.player.getUuid())==null?"Ping  --":"Ping  "+m.getNetworkHandler().getPlayerListEntry(m.player.getUuid()).getLatency()+" ms";
   case 8 -> m.world.getRegistryKey().getValue().getPath();
   default -> "";};c.drawText(t,v,x,y,0xFFFFFFFF,true);y+=11;}
  if(enabled[5]){int bx=8,by=c.getScaledWindowHeight()-48;String[] k={"W","A","S","D"};boolean[] on={m.options.forwardKey.isPressed(),m.options.leftKey.isPressed(),m.options.backKey.isPressed(),m.options.rightKey.isPressed()};for(int j=0;j<4;j++){int xx=bx+(j==0?18:(j-1)*18),yy=by+(j==0?0:18);c.fill(xx,yy,xx+16,yy+16,on[j]?color:0xAA20202C);c.drawCenteredTextWithShadow(t,k[j],xx+8,yy+4,0xFFFFFFFF);}}
  if(enabled[6]){int yy=c.getScaledWindowHeight()-65;for(int slot=36;slot<40;slot++){var s=m.player.getInventory().getStack(slot);if(!s.isEmpty()){c.drawItem(s,8,yy);if(s.getCount()>1)c.drawText(t,String.valueOf(s.getCount()),16,yy+8,0xFFFFFFFF,true);yy-=18;}}}
 }
 static class Settings extends Screen{
  Settings(){super(Text.literal("Night Visuals"));}
  protected void init(){int x=width/2-150,y=45;for(int i=0;i<names.length;i++){final int n=i;addDrawableChild(ButtonWidget.builder(Text.literal(names[i]+": "+(enabled[i]?"ON":"OFF")),b->{enabled[n]=!enabled[n];b.setMessage(Text.literal(names[n]+": "+(enabled[n]?"ON":"OFF")));save();}).dimensions(x+(i%2)*152,y+(i/2)*25,148,22).build());}
   addDrawableChild(ButtonWidget.builder(Text.literal("Accent: "+(color==0xFFA78BFA?"Purple":color==0xFF55DDFF?"Cyan":"Green")),b->{color=color==0xFFA78BFA?0xFF55DDFF:color==0xFF55DDFF?0xFF55FFAA:0xFFA78BFA;b.setMessage(Text.literal("Accent: "+(color==0xFFA78BFA?"Purple":color==0xFF55DDFF?"Cyan":"Green")));save();}).dimensions(x,y+125,300,22).build());
   addDrawableChild(ButtonWidget.builder(Text.literal("Done"),b->close()).dimensions(x,y+155,300,22).build());}
  public void render(DrawContext c,int mx,int my,float delta){c.fill(0,0,width,height,0xEE0B0B13);c.drawCenteredTextWithShadow(textRenderer,title,width/2,20,0xFFA78BFA);super.render(c,mx,my,delta);}
 }
}
