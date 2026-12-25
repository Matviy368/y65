using System.Diagnostics;
using System.Drawing;
using System.Windows.Forms;
ApplicationConfiguration.Initialize();
Application.Run(new Launcher());
class Launcher : Form {
 string mods=Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData),".minecraft","mods");
 Label status=new(){Text="FABRIC 1.21.11  /  JAVA EDITION",AutoSize=true,ForeColor=Color.Silver,Location=new Point(35,150)};
 public Launcher(){
 Text="Night Visuals";ClientSize=new Size(780,480);BackColor=Color.FromArgb(12,12,20);ForeColor=Color.White;StartPosition=FormStartPosition.CenterScreen;
 Controls.Add(new Label{Text="NIGHT / VISUALS",Font=new Font("Segoe UI",28,FontStyle.Bold),AutoSize=true,Location=new Point(30,45),ForeColor=Color.MediumPurple});
 Controls.Add(status);
 Add("PLAY  •  OFFICIAL LAUNCHER",35,215,300,()=>{try{Process.Start(new ProcessStartInfo("shell:AppsFolder\\Microsoft.4297127D64EC6_8wekyb3d8bbwe!Minecraft"){UseShellExecute=true});status.Text="Открывается официальный лаунчер. Выберите Fabric 1.21.11.";}catch{status.Text="Не найден Microsoft Store лаунчер. Откройте установленный Minecraft Launcher вручную.";}}); 
 Add("OPEN MODS FOLDER",35,275,300,()=>{Directory.CreateDirectory(mods);Process.Start(new ProcessStartInfo(mods){UseShellExecute=true});});
 Add("INSTALL BUILT MOD",390,215,300,Install);
 Add("OPEN CONFIG FOLDER",390,275,300,()=>{string p=Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData),".minecraft","config");Directory.CreateDirectory(p);Process.Start(new ProcessStartInfo(p){UseShellExecute=true});});
 Controls.Add(new Label{Text="01  Install Fabric + Fabric API\n02  Install Night Visuals JAR\n03  Play using your official account\n\nIn game: Right Shift = HUD settings",AutoSize=true,Location=new Point(35,350),ForeColor=Color.Silver});
 }
 void Add(string text,int x,int y,int w,Action action){var b=new Button{Text=text,Location=new Point(x,y),Size=new Size(w,45),BackColor=Color.FromArgb(80,55,135),ForeColor=Color.White,FlatStyle=FlatStyle.Flat};b.Click+=(_,_)=>action();Controls.Add(b);}
 void Install(){using var f=new OpenFileDialog{Filter="Night Visuals|night-visuals*.jar"};if(f.ShowDialog()!=DialogResult.OK)return;Directory.CreateDirectory(mods);File.Copy(f.FileName,Path.Combine(mods,Path.GetFileName(f.FileName)),true);status.Text="Мод скопирован. Убедитесь, что Fabric API установлен.";}
}
