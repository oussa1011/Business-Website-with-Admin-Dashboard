import { Routes } from '@angular/router';
import { HomeComponent } from './pages/home.component';
import { ServicesComponent } from './pages/services.component';
import { WorkComponent } from './pages/work.component';
import { AboutComponent } from './pages/about.component';
import { ContactComponent } from './pages/contact.component';
import { AdminComponent } from './pages/admin.component';
import { ProjectDetailComponent } from './pages/project-detail.component';
export const routes:Routes=[{path:'',component:HomeComponent,title:'Nova Digital — Digital products built for growth'},{path:'services',component:ServicesComponent,title:'Services — Nova Digital'},{path:'work',component:WorkComponent,title:'Selected work — Nova Digital'},{path:'work/:slug',component:ProjectDetailComponent,title:'Project details — Nova Digital'},{path:'about',component:AboutComponent,title:'About — Nova Digital'},{path:'contact',component:ContactComponent,title:'Contact — Nova Digital'},{path:'admin',component:AdminComponent,title:'Admin — Nova Digital'},{path:'**',redirectTo:''}];
