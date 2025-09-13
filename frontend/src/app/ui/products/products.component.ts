import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-products',
  standalone: false,
  templateUrl: './products.component.html',
  styleUrl: './products.component.css'
})
export class ProductsComponent  implements OnInit {
  products : any;
  constructor(private http : HttpClient) {
  }
  ngOnInit() {
    // this.http.get("http://localhost:9999/inventory-service/api/products")
    this.http.get("http://localhost:8098/api/products")
      .subscribe({
        next : data => {
          this.products = data;
        },
        error : err => {
          console.log(err);
        }
      });
  }


}
