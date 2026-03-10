import { inject } from '@angular/core';
import { Router, CanActivateFn } from '@angular/router';
import { ApiService } from '../services/api.service';

export const authGuard: CanActivateFn = () => {
    const api = inject(ApiService);
    const router = inject(Router);
    if (api.isLoggedIn$.value) return true;
    router.navigate(['/login']);
    return false;
};
