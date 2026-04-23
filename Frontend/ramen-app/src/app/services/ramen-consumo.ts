import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class RamenConsumoService {

  private apiUrl = 'http://localhost:8080/api/ramen/consumo';

  constructor(private http: HttpClient) {}

  /** ✅ Crear consumo */
  create(data: any): Observable<any> {
    return this.http.post<any>(this.apiUrl, data);
  }

  /** ✅ Subir foto del consumo */
  uploadPhoto(id: number, formData: FormData): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/${id}/foto`, formData);
  }

  /** ✅ Obtener todos los consumos */
  getAll(): Observable<any[]> {
    return this.http.get<any[]>(this.apiUrl);
  }

  /** ✅ Obtener consumos por fecha */
  getByFecha(fecha: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/fecha/${fecha}`);
  }

  /** ✅ BORRAR consumo (ESTE ES EL NUEVO MÉTODO) */
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  update(id: number, body: any): Observable<any> {
    return this.http.put<any>(`${this.apiUrl}/${id}`, body);
  }

  getById(id: number): Observable<any> {
  return this.http.get<any>(`${this.apiUrl}/${id}`);
}

}
