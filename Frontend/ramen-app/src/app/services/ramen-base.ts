import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class RamenBaseService {

  private apiUrl = 'http://localhost:8080/api/ramen/base';

  constructor(private http: HttpClient) {}

  /**
   * Obtener todos los ramen base
   */
  getAll(): Observable<any[]> {
    return this.http.get<any[]>(this.apiUrl);
  }

  /**
   * Crear un nuevo ramen base
   */
  create(data: any): Observable<any> {
    return this.http.post<any>(this.apiUrl, data);
  }

  /**
   * Subir / reemplazar foto base del ramen
   */
  uploadPhoto(id: number, formData: FormData): Observable<void> {
    return this.http.post<void>(`${this.apiUrl}/${id}/foto`, formData);
  }

  deleteWithConsumos(id: number) {
    return this.http.delete(`${this.apiUrl}/${id}/cascade`);
  }
}
